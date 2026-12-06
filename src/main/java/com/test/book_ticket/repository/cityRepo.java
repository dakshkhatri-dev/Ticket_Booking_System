package com.test.book_ticket.repository;

import com.test.book_ticket.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface cityRepo extends JpaRepository<City,Long> {

    boolean existsByNameAndState(String name, String state);
}
