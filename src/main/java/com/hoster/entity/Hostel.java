package com.hoster.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "hostels")
public class Hostel extends BaseEntity{

    @Column(nullable = false, length = 100)
    private String hostelName;

    @Column(nullable = false, length = 250)
    private String address;

    @Column(nullable = false, length = 50)
    private String city;

    @Column(nullable = false, length = 50)
    private String state;

    @Column(nullable = false, length = 8)
    private String pincode;

    @Column(nullable = false, length = 15)
    private String contactNumber;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
}
