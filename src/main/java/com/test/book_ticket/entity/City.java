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
    private Long Id;

    @Column(name = "name" , nullable = false )
    private String name;

    @Column(name = "state" , nullable = false )
    private String state;
}
