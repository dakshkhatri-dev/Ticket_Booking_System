package com.test.book_ticket.service;


import com.test.book_ticket.dto.cityRequestDto;
import com.test.book_ticket.dto.cityResponseDto;
import com.test.book_ticket.entity.City;
import com.test.book_ticket.exception.AlreadyExistException;
import com.test.book_ticket.exception.NotFoundException;
import com.test.book_ticket.repository.cityRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class cityService {
    public cityRepo cityrepo ;

    public cityService(cityRepo cityrepo){
        this.cityrepo = cityrepo ;
    }

// Create service
    /**
     * service -  check city already exist or not , if exist throw error else create new save and return as dto object */

    public cityResponseDto createCity(cityRequestDto req) {


        if (cityrepo.existsByNameAndState(req.name(),  req.state())) {
            throw new AlreadyExistException(
                    "City already exists in this state"
            );
        }

        City city = new City();
          city.setName(req.name().toLowerCase().trim());
          city.setState(req.state().toLowerCase().trim());

         City savedCity = cityrepo.save(city);

         return new cityResponseDto(savedCity.getId(),savedCity.getName(),savedCity.getState());

    }


    // Update service
/**
 * service first check  incoming id exist or not if not , notfoundexception , if yes check does old and new data not same
 * update value via setters , and save return cityDto with updated data to controller
 * Duty completed */

 public cityResponseDto updateCity(cityResponseDto req) {

        City city = cityrepo.findById(req.Id()).orElse(null);

        if (city == null) {
            throw new NotFoundException("City not found , please create a new one");
        }
        if (city.getName().equals(req.name())&& city.getState().equals(req.state())) {
            throw new AlreadyExistException("New value must be different from existing !");
        }

        city.setName(req.name());
        city.setState(req.state());
        City savedCity = cityrepo.save(city);

        return new cityResponseDto(savedCity.getId(),savedCity.getName(),savedCity.getState());

 }

// GET Service
    /**
     * this service -  get all records , create object of each record then add each to list
     * return list to controller */
 public List<cityResponseDto> getAllCity(){



     ArrayList<cityResponseDto> cityDtos = new ArrayList<>();

     for (City city1 : cityrepo.findAll()) {
         cityDtos.add(new cityResponseDto(city1.getId(),city1.getName(),city1.getState()));
     }
     if (cityDtos.isEmpty()) {
         throw new NotFoundException("No records Available , Create new One ");
     }
     return cityDtos;
 }

 // Delete
    public boolean deleteCity(Long id ) {
     City city = cityrepo.findById(id).orElse(null);
     if (city == null) {
            throw new NotFoundException("Record Not Found , Delete Unsuccessful ");
     }
        cityrepo.delete(city);
     if (!cityrepo.existsById(id)) {
         return true ;
     };
     return false;

    }
}
