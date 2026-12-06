package com.test.book_ticket.controller;

import com.test.book_ticket.dto.ApiRequestCity;
import com.test.book_ticket.dto.ApiSuccessResponse;
import com.test.book_ticket.dto.cityDto;
import com.test.book_ticket.service.cityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class cityController {

      private  cityService cityService;
      public cityController(cityService cityService) {
          this.cityService = cityService;
      }

      /**  secured
       * ApiRequestCity - it is a Dto for incoming request for post , it includes name and state .
       * ApiSuccessResponse - it is a common success response consist of message and body
       * cityDto -  it is an object for created or updated entity , used to take data from database and then return to client
       * cityService -  verifies incoming name and state may not exist in records , and create new entity save and then update cityDto for return to controller .
       * Controller -  in return generated response with Response Entity .status .body
       * Exception - Already Exist Exception //  MethodArgumentNotValidException*/
    @PostMapping("/city")
    public ResponseEntity<ApiSuccessResponse<cityDto>> createCity(@Valid  @RequestBody ApiRequestCity apiRequestCity){

          cityDto createdData = cityService.createCity(apiRequestCity);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdData.Id())
                .toUri();


        return ResponseEntity.created(location)
                .body(new ApiSuccessResponse<>(" CREATE_SUCCESS ",createdData));
    }


    @PutMapping("/city")
    /** secured
     * cityDto here - used as receiver and response both
     * Exceptions -  Not Found Exception // Already Exist Exception //MethodArgumentNotValidException*/
    public ResponseEntity<ApiSuccessResponse<cityDto>> updateCity(@Valid  @RequestBody cityDto req ){

        cityDto updatedData = cityService.updateCity(req);

        return ResponseEntity.ok().body(new ApiSuccessResponse<>(" UPDATE_SUCCESS ",updatedData));
    }

    //GET All
    @GetMapping("/city")
    /**  public
     * GET -  get record list send to client
     * It uses success response send single object or list
     * Exceptions -  record not found [class - NOT found Exception ]*/
    public ResponseEntity<ApiSuccessResponse<List<cityDto>>> getCity(){

            List<cityDto> cityList = cityService.getAllCity();

       return ResponseEntity.ok().body(new ApiSuccessResponse<>(" GET_SUCCESS ",cityList));
    }

    //Delete
    /**  secured
     * Require city id ,via path
     * Exceptions -  Record not found .
     * Return 204 no, Body needed */

    @DeleteMapping("/city/{id}")
    public ResponseEntity<Void>  deleteCity(@PathVariable Long id){
            boolean deleted = cityService.deleteCity(id);

            if(deleted){
            return ResponseEntity.noContent().build();
            }
            return ResponseEntity.badRequest().build();
    }
}
