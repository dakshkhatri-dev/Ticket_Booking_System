package com.test.book_ticket.service;

import com.test.book_ticket.dto.AccountMapDto;
import com.test.book_ticket.dto.SignUpRequestDto;
import com.test.book_ticket.entity.Account;
import com.test.book_ticket.exception.AlreadyExistException;
import com.test.book_ticket.exception.InvalidCredentialException;
import com.test.book_ticket.exception.NotFoundException;
import com.test.book_ticket.repository.AccountRepo;
import com.test.book_ticket.security.JwtService;
import com.test.book_ticket.util.OtpUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;


@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    ///  Dependency Injections ///
    private final AccountRepo accountRepo;
    private final OtpUtil otpService;
    private final EmailService emailService;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;


    public AuthService(AccountRepo accountRepo ,
                       OtpUtil otpGenerator,
                       EmailService emailService,
                       JwtService jwtService, BCryptPasswordEncoder passwordEncoder) {
        this.accountRepo = accountRepo;
        this.otpService = otpGenerator;
        this.emailService = emailService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }


       enum  VerificationResult {
        ATTEMPT_LIMIT_EXCEEDED,
           OTP_EXPIRED,
           SUCCESS,
           INVALID,
           NOT_FOUND
       }

       /// Thread safe Map For Temporary user data for OTP Verification ///
       /// Use Create , remove , In case of Update [Overwrite with New Instance] or,
       /// It is thread safe Normal setters also Fine  ///

          ConcurrentHashMap<String, AccountMapDto> pendingSignupUsers = new ConcurrentHashMap<>();




    ///============================================================================================================///

       /// Method For signup call - Generate Otp, Create Temporary file of User, Set details for verification ///

      public String  addCredentials(SignUpRequestDto req ){

                String name = req.name().trim();
                String email = req.email().trim().toLowerCase(Locale.ROOT);
                String password = req.password().trim();

               /// Verification of Database ///
          log.info("user arrived");
            if (accountRepo.existsByEmail(email)){

                throw new AlreadyExistException(  "Email is already exist");
            }

            /// OTP ///

            String Otp = otpService.generateOtp();

            log.info("Otp generated: Test Otp : "+ Otp);

            /// Hashing ///

            String hashedOtp = otpService.toHash(Otp);

            String hashedPassword = passwordEncoder.encode(password);


            /// Temporary Data of user for OTP Verification ///

            AccountMapDto accountData = new AccountMapDto();
              accountData.setEmail(email);
                accountData.setAttempts(0);
                accountData.setName(name);
                accountData.setOtpHash(hashedOtp);
                accountData.setPasswordHash(hashedPassword);
                accountData.setExpiresAt(Instant.now().plus(Duration.ofMinutes(5)));
                accountData.setLastSentAt(Instant.now());

             /// Concurrent Map, Thread Safe lock the bucket and safely access It ;
             /// Compute - Supports CRUD using lambda,  One method for whole execution make it dynamic ;
             ///compute if not found key , value = null ;

          AtomicReference<VerificationResult> result = new AtomicReference<>(VerificationResult.NOT_FOUND);
              pendingSignupUsers.compute(email ,(k,old)->{
                  if(old != null && Instant.now().isBefore(old.getLastSentAt().plus(Duration.ofSeconds(60)))){
                      result.set(VerificationResult.INVALID);
                      return old ;
                  }

                  return accountData;
              });

           if(result.get()==VerificationResult.INVALID){
               throw new AlreadyExistException("Try After One minute OR Verify With Last Otp");
           }


           /// emailService.toSendOtp(email, Otp);

                  return "Otp Delivered Successfully";
      }

    ///===========================================================================================================///





    ///===========================================================================================================///
           /// Method For Verification Of Otp and Account Setup For User, clear temporary storage ///

     public String verifyOtp(String email, String otp){

         /// Note - email and otp are trimmed and in ready to use form

         AtomicReference<VerificationResult> result = new AtomicReference<>(VerificationResult.NOT_FOUND);
         AtomicReference<AccountMapDto> data = new AtomicReference<>();

         pendingSignupUsers.computeIfPresent(email,(k,v)->{
                if(v.getAttempts()>=5 ){
                    result.set(VerificationResult.ATTEMPT_LIMIT_EXCEEDED);
                    return null;
                }
                 if (Instant.now().isAfter(v.getExpiresAt())){
                     result.set(VerificationResult.OTP_EXPIRED);
                     return null;
                 }
                 if(otpService.verifyOtp(otp,v.getOtpHash())){
                     result.set(VerificationResult.SUCCESS);
                     data.set(v);
                     return null ;
                 }
                 v.setAttempts(v.getAttempts() + 1);
                 log.info("Test data attempts :"+ v.getAttempts());
                 result.set(VerificationResult.INVALID);
                 return v ;
         });
                 if(result.get()==VerificationResult.SUCCESS){
                        Account user = new Account();
                        user.setEmail(data.get().getEmail());
                        user.setName(data.get().getName());
                        user.setPassword(data.get().getPasswordHash());

                     accountRepo.save(user);

                     return result.get().toString();
                 }

         return result.get().toString();
     }


     /// Login Method

    public String login(String email, String password){

        Account user = accountRepo.findByEmail(email).orElseThrow(()->new NotFoundException("User Not Found"));

          if(!passwordEncoder.matches(password,user.getPassword())){
              throw new InvalidCredentialException("Invalid Password");
          }
          return jwtService.generateToken(user);
    }


}
