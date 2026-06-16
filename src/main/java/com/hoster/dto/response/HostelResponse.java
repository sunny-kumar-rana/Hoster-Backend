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
public class HostelResponse {

    private UUID id;

    private String hostelName;

    private String city;

    private String state;

    private boolean active;
}
