package com.hoster.repository;

import com.hoster.entity.Bed;
import com.hoster.entity.Occupancy;
import com.hoster.entity.Resident;
import com.hoster.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OccupancyRepository extends JpaRepository<Occupancy, UUID> {
    List<Occupancy> findByActiveTrue();
    Page<Occupancy> findByActiveTrue(Pageable pageable);

    List<Occupancy> findByActiveFalse();

    Optional<Occupancy> findByResidentAndActiveTrue(Resident resident);

    Optional<Occupancy> findByBedAndActiveTrue(Bed bed);

    boolean existsByResidentAndActiveTrue(Resident resident);

    boolean existsByBedAndActiveTrue(Bed bed);

    long countByActiveTrueAndBedRoomHostelOwner(User owner);
}
