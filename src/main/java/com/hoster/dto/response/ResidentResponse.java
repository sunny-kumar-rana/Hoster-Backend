package com.hoster.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResidentResponse {
    private UUID id;
    private String fullName;
    private String phone;
    private String aadharNumber;
    private LocalDate joiningDate;
    private boolean active;
}
