package com.hoster.entity;

import com.hoster.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Rent extends BaseEntity{
    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column
    private LocalDate dueDate;

    @Column
    private LocalDate paidDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;
}
