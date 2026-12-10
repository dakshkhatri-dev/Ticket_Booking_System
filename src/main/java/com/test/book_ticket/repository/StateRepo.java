package com.test.book_ticket.repository;

import com.test.book_ticket.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateRepo extends JpaRepository<State,Long> {


}
