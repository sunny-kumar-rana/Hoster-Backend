package com.hoster.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rooms")
public class Room extends BaseEntity{
    @Column(nullable = false)
    private String roomNumber;

    @Column(nullable = false)
    private Integer totalBeds;

    @Column(nullable = false)
    private Integer occupiedBeds;

    @Column(nullable = false)
    private boolean active;

    @ManyToOne
    @JoinColumn(name = "hostel_id")
    private Hostel hostel;
}
