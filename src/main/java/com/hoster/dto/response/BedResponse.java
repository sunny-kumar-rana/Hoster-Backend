package com.hoster.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BedResponse {
    private UUID id;
    private String bedNumber;
    private boolean occupied;
    private boolean active;
    private UUID roomId;
}
