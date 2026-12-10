package com.test.book_ticket.service;


import com.test.book_ticket.dto.CityRequestDto;
import com.test.book_ticket.dto.CityResponseDto;
import com.test.book_ticket.entity.City;
import com.test.book_ticket.exception.AlreadyExistException;
import com.test.book_ticket.exception.NotFoundException;
import com.test.book_ticket.repository.CityRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityService {
    private final CityRepo cityrepo ;

    public CityService(CityRepo cityrepo){
        this.cityrepo = cityrepo ;
    }

// Create service

    /**
     * service -  check city already exist or not , if exist throw error else create new save and return as dto object */

    public CityResponseDto createCity(CityRequestDto req) {

        String name = req.name().trim();
        String state = req.state().trim();

        if (cityrepo.existsByNameIgnoreCaseAndStateIgnoreCase(name,state)) {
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
     String state = req.state().trim();

        City city = cityrepo.findById(id).orElseThrow(() -> new NotFoundException("City not found"));


     if (cityrepo.existsByNameIgnoreCaseAndStateIgnoreCaseAndIdNot(name, state, id)) {
         throw new AlreadyExistException("City already exists in this state");
     }

        city.setName(name);
        city.setState(state);
        City savedCity = cityrepo.save(city);

        return toResponse(savedCity);

 }

// GET Service

 public List<CityResponseDto> getAllCity(){

     ArrayList<CityResponseDto> cityDtos = new ArrayList<>();

     for (City city : cityrepo.findAll()) {
         cityDtos.add(toResponse(city));
     }
     return cityDtos;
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

    public List<CityResponseDto> createCities(List<CityRequestDto> requests) {
           List<City> citylist = requests .stream()
                   .map(req -> {
                       String name = req.name().trim();
                       String state = req.state().trim();

                       if(cityrepo.existsByNameIgnoreCaseAndStateIgnoreCase(name,state)){
                           throw  new AlreadyExistException( "City : " +name+" "+" already exists in state : " + state );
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
        return new CityResponseDto(city.getId(), city.getName(), city.getState());
    }
}
