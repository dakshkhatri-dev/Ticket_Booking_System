package com.test.book_ticket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "cities",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_name_state",
                        columnNames = {"name", "state"}
                )
        }
)
@Getter
@Setter
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city_name" , nullable = false )
    private String name;


    // State Column  prevents duplication of same city in same state, filter, can be a different table, IF feel messed  .
    // One Possible Bug - if State name written with different spellings it will be a problem , and also for name of city .
    @Column(name = "state" , nullable = false )
    private String state;
}
