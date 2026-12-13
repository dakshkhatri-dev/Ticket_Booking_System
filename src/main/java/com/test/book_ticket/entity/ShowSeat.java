package com.test.book_ticket.entity;

import com.test.book_ticket.enums.SeatStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "show_seat")
@Getter
@Setter
@NoArgsConstructor
public class ShowSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_id" ,nullable = false)
     private Show show ;

    @ManyToOne(fetch = FetchType.LAZY)// one seat can appear in many shows at different times
    @JoinColumn(name = "seat_id",nullable = false)
    private Seat seat;

    @Column(name = "price" ,nullable = false )
    private double price;

    @Column(name = "seat_status",nullable = false)
    @Enumerated(EnumType.STRING)
    private SeatStatus status=SeatStatus.AVAILABLE;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;
}
