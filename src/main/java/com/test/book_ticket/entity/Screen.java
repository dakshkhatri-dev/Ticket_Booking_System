package com.test.book_ticket.entity;

import com.test.book_ticket.enums.ScreenFormat;
import com.test.book_ticket.enums.ScreenStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;

@Entity
@Table(name = "screen",
        uniqueConstraints = @UniqueConstraint(
                name = "PK_name_theareId" ,
                columnNames = {"screen_name","theatre_id"}
        )
      )
@Getter
@Setter
@NoArgsConstructor
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "theatre_id" , nullable = false)
    private Theatre theatre;

    @Column( nullable = false)
    private String name ;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ScreenStatus status=ScreenStatus.ACTIVE;

    @Column(name = "screen_format",nullable = false)
    private ScreenFormat screen = ScreenFormat.TWO_D;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;
}
