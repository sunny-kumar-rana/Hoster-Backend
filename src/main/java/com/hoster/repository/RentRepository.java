package com.hoster.repository;

import com.hoster.entity.Rent;
import com.hoster.entity.Resident;
import com.hoster.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface RentRepository extends JpaRepository<Rent, UUID> {
    List<Rent> findByStatus(PaymentStatus status);
    List<Rent> findByResident(Resident resident);
    List<Rent> findByDueDateBeforeAndStatus(LocalDate date, PaymentStatus status);
    long countByStatus(PaymentStatus status);
    long countByDueDateBeforeAndStatus(LocalDate date, PaymentStatus status);
}
