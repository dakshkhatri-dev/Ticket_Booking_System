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

        if (cityrepo.existsByNameAndState(name,  state)) {
            throw new AlreadyExistException(
                    "City already exists in this state"
            );
        }

        City city = new City();
          city.setName(name);
          city.setState(state);

         City savedCity = cityrepo.save(city);

         return new CityResponseDto(savedCity.getId(),savedCity.getName(),savedCity.getState());

    }


    // Update service
/**
 * service first check  incoming id exist or not if not , notfoundexception , if yes check does old and new data not same
 * update value via setters, and save, return CityResponseDto with updated data to controller
 * Duty completed */

 public CityResponseDto updateCity(CityRequestDto req , Long id) {

     String name = req.name().trim();
     String state = req.state().trim();

        City city = cityrepo.findById(id).orElse(null);

        if (city == null) {
            throw new NotFoundException("City not found , please create a new one");
        }
        if (city.getName().equals(name)&& city.getState().equals(state)) {
            throw new AlreadyExistException("New value must be different from existing !");
        }

        city.setName(name);
        city.setState(state);
        City savedCity = cityrepo.save(city);

        return new CityResponseDto(savedCity.getId(),savedCity.getName(),savedCity.getState());

 }

// GET Service

 public List<CityResponseDto> getAllCity(){

     ArrayList<CityResponseDto> cityDtos = new ArrayList<>();

     for (City city1 : cityrepo.findAll()) {
         cityDtos.add(new CityResponseDto(city1.getId(),city1.getName(),city1.getState()));
     }

     return cityDtos;
 }

 // Delete
    public void deleteCity(Long id ) {
     City city = cityrepo.findById(id).orElse(null);
     if (city == null) {
            throw new NotFoundException("Record Not Found , Delete Unsuccessful ");
     }
        cityrepo.delete(city);
    }
}
