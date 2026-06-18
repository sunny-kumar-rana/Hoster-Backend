package com.hoster.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "beds")
public class Bed extends BaseEntity{

    @Column(nullable = false)
    private String bedNumber;

    @Column(nullable = false)
    private boolean occupied;

    @Column(nullable = false)
    private boolean active;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
}
