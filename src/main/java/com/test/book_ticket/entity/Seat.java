package com.test.book_ticket.entity;

import com.test.book_ticket.enums.SeatStatus;
import com.test.book_ticket.enums.SeatType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;


@Entity
@Table(name = "seat")
@Getter
@Setter
@NoArgsConstructor
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screen_id",nullable = false)
    private Screen screen;

    @Column(name = "seat_num", nullable = false)
    private String seatNo;

    @Column(name = "row_label", nullable = false)
    private String rowLabel;

    @Column(name = "seat_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private SeatType seatType = SeatType.GOLD;


    @Enumerated(EnumType.STRING)
    private SeatStatus status = SeatStatus.AVAILABLE; // It can either be available or damaged .

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;
}
