package com.test.book_ticket.entity;

import com.test.book_ticket.enums.Language;
import com.test.book_ticket.enums.ScreenFormat;
import com.test.book_ticket.enums.SeatStatus;
import com.test.book_ticket.enums.ShowStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "ticket")
@Getter
@Setter
@NoArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(name = "seat_num", nullable = false)
    private int seatNumber;

    @Column(name = "movie_name", nullable = false)
    private String movieName;

    @Column(name = "screen_name", nullable = false)
    private String screenName;

    @Column(name = "screen_format", nullable = false)
    private ScreenFormat screenFormat;   // 2D, 3D, IMAX

    @Column(nullable = false)
    private Language language;

    @Column(name = "show_date", nullable = false)
    private LocalDate showDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "user_email", nullable = false)
    private String userEmail;

    @Column(name = "payment_id", nullable = false)
    private String paymentId;

    private ShowStatus status =  ShowStatus.UPCOMING;
}
