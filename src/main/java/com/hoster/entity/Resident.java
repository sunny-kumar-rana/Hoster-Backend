package com.hoster.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "residents")
public class Resident extends BaseEntity{
    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    @Pattern(regexp = "^[0-9]{10}$", message = "invalid number")
    private String phone;

    @Column(nullable = false, unique = true)
    @Pattern(regexp = "^[0-9]{12}$", message = "invalid aadhar number")
    private String aadharNumber;

    @Column(nullable = false)
    private LocalDate joiningDate;

    @Column(nullable = false)
    private boolean active;
}
