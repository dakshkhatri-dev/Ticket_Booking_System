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
                        name = "uk_name_state",
                        columnNames = {"name", "state_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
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
