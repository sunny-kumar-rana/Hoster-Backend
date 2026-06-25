package com.hoster.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {
    private Long totalHostels;
    private Long totalRooms;
    private Long totalBeds;
    private Long occupiedBeds;
    private Long vacantBeds;
    private Long activeResidents;
    private Long pendingRents;
    private Long overdueRents;
}
