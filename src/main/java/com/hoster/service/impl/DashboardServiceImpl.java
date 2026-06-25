package com.hoster.service.impl;

import com.hoster.dto.response.DashboardResponse;
import com.hoster.entity.User;
import com.hoster.enums.PaymentStatus;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.repository.*;
import com.hoster.service.interfaces.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {
    private final UserRepository userRepository;
    private final HostelRepository hostelRepository;
    private final RoomRepository roomRepository;
    private final BedRepository bedRepository;
    private final OccupancyRepository occupancyRepository;
    private final RentRepository rentRepository;

    @Override
    public DashboardResponse getDashboard() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User owner = userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Owner not found"));
        Long hostels = hostelRepository.countByOwner(owner);
        Long rooms = roomRepository.countByHostelOwner(owner);
        Long beds = bedRepository.countByRoomHostelOwner(owner);
        Long occupiedBeds = bedRepository.countByOccupiedTrueAndRoomHostelOwner(owner);
        Long vacantBeds = bedRepository.countByOccupiedFalseAndRoomHostelOwner(owner);
        Long activeResidents = occupancyRepository.countByActiveTrueAndBedRoomHostelOwner(owner);
        Long pendingRents = rentRepository.countByStatus(PaymentStatus.PENDING);
        Long overdueRents = rentRepository.countByDueDateBeforeAndStatus(LocalDate.now(), PaymentStatus.PENDING);

        return DashboardResponse.builder()
                .totalHostels(hostels)
                .totalRooms(rooms)
                .totalBeds(beds)
                .occupiedBeds(occupiedBeds)
                .vacantBeds(vacantBeds)
                .activeResidents(activeResidents)
                .pendingRents(pendingRents)
                .overdueRents(overdueRents)
                .build();
    }
}
