package com.hoster.repository;

import com.hoster.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ResidentRepository extends JpaRepository<Resident, UUID> {
    Optional<Resident> findByAadharNumber (String aadharNumber);
    boolean existsByAadharNumber(String aadharNumber);
}
