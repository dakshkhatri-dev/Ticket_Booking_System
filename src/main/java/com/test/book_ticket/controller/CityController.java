package com.test.book_ticket.controller;

import com.test.book_ticket.dto.*;
import com.test.book_ticket.service.CityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1")
public class CityController {

      private final CityService cityService;
      public CityController(CityService cityService) {
          this.cityService = cityService;
      }
  // Create

      /**  secured
       * ApiRequestCity - it is a Dto for incoming request for post , it includes name and state .
       * ApiSuccessResponse - it is a common success response consist of message and body
       * cityService -  verifies incoming name and state may not exist in records , and create new entity save and then update cityDto for return to controller .
       * Controller -  in return generated response with Response Entity .status .body
       * Exception - Already Exist Exception //  MethodArgumentNotValidException*/

    @PostMapping("/city")
    public ResponseEntity<ApiSuccessResponse<CityResponseDto>> createCity(@Valid  @RequestBody CityRequestDto cityRequestDto){

         CityResponseDto createdData = cityService.createCity(cityRequestDto);

       URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdData.id())
                .toUri();

        return ResponseEntity.created(location)
                .body(new ApiSuccessResponse<>("CREATE_SUCCESS",createdData));
    }

   // Create in Bulk

    /** It receives array/list of objects, From JSON As a list of Objects , each object are the instance of CityRequestDto
     * It returns list of objects , each object is instance of CityResponseDto */

    @PostMapping("/city/bulk")
    public ResponseEntity<ApiSuccessResponse<List<CityResponseDto>>> createcitybulk (@Valid @RequestBody List<CityRequestDto> req){
                             List<CityResponseDto>   createdCities = cityService.createCities(req) ;

                 return ResponseEntity.ok(new ApiSuccessResponse<>("CREATE_SUCCESS",createdCities));
    }


    // Update

    /** secured - To be done
     * Exceptions -  Not Found Exception // Already Exist Exception //MethodArgumentNotValidException*/

    @PutMapping("/city/{id}")
    public ResponseEntity<ApiSuccessResponse<CityResponseDto>> updateCity(@Valid  @RequestBody CityRequestDto req ,@PathVariable Long id){

        CityResponseDto updatedData = cityService.updateCity(req ,id);

        return ResponseEntity.ok().body(new ApiSuccessResponse<>("UPDATE_SUCCESS",updatedData));
    }

    //GET All

    /**  public
     * GET -  get record list send to client
     * It uses success response send single object or list
     * Exceptions -  record not found [class - NOT found Exception ]*/

    @GetMapping("/city")
    public ResponseEntity<ApiSuccessResponse<List<CityResponseDto>>> getCity(){

            List<CityResponseDto> cityList = cityService.getAllCity();

       return ResponseEntity.ok().body(new ApiSuccessResponse<>("GET_SUCCESS",cityList));
    }

    //Delete

    /**  secured
     * Require city id ,via path
     * Exceptions -  Record not found .
     * Return 204 no, Body needed */

    @DeleteMapping("/city/{id}")
    public ResponseEntity<Void>  deleteCity(@PathVariable Long id){
            cityService.deleteCity(id);
            return ResponseEntity.noContent().build();
    }
}
