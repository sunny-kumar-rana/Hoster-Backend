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
public class OccupancyResponse {
    private UUID id;

    private UUID residentid;

    private String residentName;

    private UUID bedId;

    private String bedNumber;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private boolean active;
}
