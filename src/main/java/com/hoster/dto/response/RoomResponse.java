package com.hoster.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomResponse {
    private UUID id;
    private String roomNumber;
    private Integer totalBeds;
    private Integer occupiedBeds;
    private boolean active;
    private UUID hostelId;
}
