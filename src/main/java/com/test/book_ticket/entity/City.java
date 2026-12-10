package com.test.book_ticket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "cities",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_city_name_state",
                        columnNames = {"city_name", "state_id"}
                )
        }
)
@Getter
@Setter

public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city_name" , nullable = false  )
    private String name;

   @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "State_id" , nullable = false)
    private State state;
}
