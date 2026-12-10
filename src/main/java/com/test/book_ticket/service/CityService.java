package com.test.book_ticket.service;


import com.test.book_ticket.dto.CityRequestDto;
import com.test.book_ticket.dto.CityResponseDto;
import com.test.book_ticket.entity.City;
import com.test.book_ticket.entity.State;
import com.test.book_ticket.exception.AlreadyExistException;
import com.test.book_ticket.exception.NotFoundException;
import com.test.book_ticket.repository.CityRepo;
import com.test.book_ticket.repository.StateRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CityService {
    private final CityRepo cityrepo ;
    private final StateRepo staterepo ;
    public CityService(CityRepo cityrepo , StateRepo staterepo) {
        this.cityrepo = cityrepo ;
        this.staterepo = staterepo ;
    }

// Create service

    /**
     * service -  check city already exist or not , if exist throw error else create new save and return as dto object */

    public CityResponseDto createCity(CityRequestDto req) {

        String name = req.name().trim();
        State state = staterepo.findById(req.state_id()).orElseThrow(()-> new NotFoundException("state not found"));

        if (cityrepo.existsByNameIgnoreCaseAndStateId(name,state.getId())) {
            throw new AlreadyExistException(
                    "City : " +name+" "+" already exists in state : " + state
            );
        }

        City city = new City();
          city.setName(name);
          city.setState(state);
         City savedCity = cityrepo.save(city);

         return toResponse(savedCity);

    }


    // Update service

/**
 * service first check  incoming id exist or not if not , notfoundexception , if yes check does old and new data not same
 * update value via setters, and save, return CityResponseDto with updated data to controller
 * Duty completed */

 public CityResponseDto updateCity(CityRequestDto req , Long id) {

     String name = req.name().trim();

     State state = staterepo.findById(req.state_id()).orElseThrow(()-> new NotFoundException("state not found"));

     City city = cityrepo.findById(id).orElseThrow(() -> new NotFoundException("City not found"));


     if (cityrepo.existsByNameIgnoreCaseAndStateIdAndIdNot(name, req.state_id(), id)) {
         throw new AlreadyExistException("City already exists in this state");
     }
         
        city.setName(name);
        city.setState(state);
        City savedCity = cityrepo.save(city);

        return toResponse(savedCity);

 }

// GET Service

 public List<CityResponseDto> getAllCity(){

         List<City> cityList = cityrepo.findAll();
         return cityList.stream().map(city -> toResponse(city)).toList();
 }

 // Delete
    public void deleteCity(Long id ) {
        City city = cityrepo.findById(id).orElseThrow(() -> new NotFoundException("City not found"));
        cityrepo.delete(city);
    }

    // Create Cities

    /**  It receives CityResquestDto objects list  , each object consist of name and state property
     *  For each object of list , first we check it exist or not ,
     * if exist - name and state both are required to be same,  also not case-sensitive so, use NameIgnoreCaseAndStateIgnoreCase
     * NameIgnoreCaseAndStateIgnoreCase  It treates Delhi / DELHI / delhi as a same text .
     * For Each Object we create transient Object of entity class , then
     * List of transient objects followed by persistence step ,
     * followed by entity lifecycle remaining steps
     * Now for Saved cities that are list of objects , each object is instance of City Entity ,
     * Mapp / For each object of list we create A CityResponseDto object and store them as a list .
     * finally return to controller which recieve the list and response . */

    @Transactional
    public List<CityResponseDto> createCities(List<CityRequestDto> requests) {
           List<City> citylist = requests .stream()
                   .map(req -> {
                       String name = req.name().trim();
                       State state =  staterepo.findById(req.state_id()).orElseThrow(()-> new NotFoundException("state not found"));

                       if(cityrepo.existsByNameIgnoreCaseAndStateId(name,req.state_id())){
                           throw  new AlreadyExistException( "City : " +name+" "+" already exists in state : " + state.getName() + ""+"StateCode : "+state.getCode() );
                       }

                       City city = new City();
                       city.setName(name);
                       city.setState(state);

                       return city ;
                   }) .toList();

           List<City> savedCities = cityrepo.saveAll(citylist);

            //List<CityResponseDto> cityDtos = savedCities.stream().map(city -> toResponse(city)).toList();

           return  savedCities.stream().map(city -> toResponse(city)).toList();
    }


    private CityResponseDto toResponse(City city) {
        return new CityResponseDto(city.getId(), city.getName(), city.getState().getCode());
    }
}
