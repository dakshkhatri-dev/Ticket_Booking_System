package com.test.book_ticket.entity;

import com.test.book_ticket.enums.Genre;
import com.test.book_ticket.enums.Language;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "movie")
@Getter
@Setter
@NoArgsConstructor
public class Movie {
    //If movie deletes show time and show seat should be deleted .
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(nullable = false )
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<Language> languages ;

    @Column(nullable = false)
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<Genre> genres;

    @Column(name = "duration",nullable = false)
    private int durationInMinutes;

    @Column(name = "release_date",nullable = false)
    private LocalDate releaseDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;

}
