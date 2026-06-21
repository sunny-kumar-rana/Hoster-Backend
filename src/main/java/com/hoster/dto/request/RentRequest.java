package com.hoster.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RentRequest {
    @NotNull
    private UUID residentId;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private  LocalDate dueDate;
}
