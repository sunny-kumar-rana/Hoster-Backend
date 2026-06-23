package com.hoster.repository;

import com.hoster.entity.Hostel;
import com.hoster.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HostelRepository extends JpaRepository<Hostel, UUID> {

    List<Hostel> findByOwner(User owner);

    Optional<Hostel> findByIdAndOwner(UUID hostelId, User Owner);

    long countByOwner(User owner);
}
