package com.test.book_ticket.entity;

import com.test.book_ticket.enums.Language;
import com.test.book_ticket.enums.ScreenFormat;
import com.test.book_ticket.enums.ShowStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "show")
@Getter
@Setter
@NoArgsConstructor
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id",nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screen_id",nullable = false)
    private Screen screen;

    @Column(name = "show_language",nullable = false)
    @Enumerated(EnumType.STRING)
    private Language language = Language.HINDI;


    @Column(name = "movie_format",nullable = false)
    @Enumerated(EnumType.STRING)
    private ScreenFormat movieFormat = ScreenFormat.DOLBY_ATMOS ;

    @Column(name = "show_status" , nullable = false)
    @Enumerated(EnumType.STRING)
    private ShowStatus status = ShowStatus.UPCOMING;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "start_time",nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time",nullable = false)
    private LocalTime endTime;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Timestamp createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Timestamp updatedAt;
}
