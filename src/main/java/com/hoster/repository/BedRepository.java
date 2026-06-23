package com.hoster.repository;

import com.hoster.entity.Bed;
import com.hoster.entity.Room;
import com.hoster.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BedRepository extends JpaRepository<Bed, UUID> {
    List<Bed> findByRoomIn(List<Room> rooms);

    Optional<Bed> findByIdAndRoomHostelOwner(UUID bedId, User owner);

    List<Bed> findByRoomHostelOwner(User owner);

    long countByRoomHostelOwner(User owner);

    long countByOccupiedTrueAndRoomHostelOwner(User Owner);

    long countByOccupiedFalseAndRoomHostelOwner(User owner);
}
