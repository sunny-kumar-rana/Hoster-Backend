package com.hoster.repository;

import com.hoster.entity.Hostel;
import com.hoster.entity.Room;
import com.hoster.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {
    List<Room> findByHostel(Hostel hostel);
    List<Room> findByHostelIn(List<Hostel> hostels);
    Optional<Room> findByIdAndHostelOwner(UUID roomId, User owner);
    long countByHostelOwner(User owner);
}
