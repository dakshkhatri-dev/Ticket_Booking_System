package com.test.book_ticket.entity;

import com.test.book_ticket.enums.TheatreStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.Instant;

@Entity
@Table(name = "theatre")// pending -  can in one city theatre with same exist , if yes for two different owners , if yes for same owner ,OR no .
                       // Requires constraints for columns accountId , theatre name , and city  .
@Getter
@Setter
@NoArgsConstructor
public class Theatre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(name = "theatre_name", nullable = false)
    private  String name;

    @Column(name = "city", nullable = false)
    private  String city;

    @Column(name = "state", nullable = false)
    private  String state;

    @Column(name = "address", nullable = false)
    private  String address; // It can also be managed by another Table with more discriptive body .

    @Column(name = "pin_code", nullable = false)
    private String pinCode;

    @Column( nullable = false)
    @Enumerated(EnumType.STRING)
    private TheatreStatus status = TheatreStatus.APPROVED;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;
}
