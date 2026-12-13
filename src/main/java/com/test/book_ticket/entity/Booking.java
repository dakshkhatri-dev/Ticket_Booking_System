package com.test.book_ticket.entity;

import com.test.book_ticket.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "booking")
@Getter
@Setter
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id",nullable = false)
    private Account account ;

    @ManyToMany
    @JoinTable(
            name = "booking_show_seat",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "show_seat_id")
    )
    private Set<ShowSeat> showSeats = new HashSet<>();

    @Column(name = "total_amount", nullable = false)
    private double totalAmount ;

    @Column(nullable = false)
    private BookingStatus status =BookingStatus.PENDING;

    @Column(name = "booked_at",nullable = false,updatable = false)
    @CreationTimestamp
    private Instant bookedAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;
}
