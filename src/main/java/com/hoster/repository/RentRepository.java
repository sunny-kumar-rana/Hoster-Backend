package com.hoster.repository;

import com.hoster.entity.Rent;
import com.hoster.entity.Resident;
import com.hoster.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface RentRepository extends JpaRepository<Rent, UUID> {
    List<Rent> findByStatus(PaymentStatus status);
    Page<Rent> findByStatus(PaymentStatus status, Pageable pageable);
    List<Rent> findByResident(UUID residentId);
    List<Rent> findByDueDateBeforeAndStatus(LocalDate date, PaymentStatus status);
    Page<Rent> findByDueDateBeforeAndStatus(LocalDate date, PaymentStatus status, Pageable pageable);

//    TODO:
//    Make rents owner-specific after
//    Resident ↔ Occupancy linkage is enhanced.

    long countByStatus(PaymentStatus status);
    long countByDueDateBeforeAndStatus(LocalDate date, PaymentStatus status);
}
