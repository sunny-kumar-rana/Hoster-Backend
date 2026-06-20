package com.hoster.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "occupancies")
public class Occupancy extends BaseEntity{

    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;

    @ManyToOne
    @JoinColumn(name = "bed_id")
    private Bed bed;

    @Column(nullable = false)
    private LocalDate checkInDate;

    @Column()
    private LocalDate checkOutDate;

    @Column(nullable = false)
    private boolean active;
}
