package com.test.book_ticket.repository;

import com.test.book_ticket.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CityRepo extends JpaRepository<City,Long> {

    // CityRepo

    boolean existsByNameIgnoreCaseAndStateId(String name, Long stateId);
    boolean existsByNameIgnoreCaseAndStateIdAndIdNot(String name, Long stateId, Long id);
}
