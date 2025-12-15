package com.iit.flightbooking.entities;

import com.iit.flightbooking.enums.TicketStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {

    private String id;

    @NotNull
    private LocalDateTime createdAt;

    @NotNull
    private TicketStatus ticketStatus;

    @NotNull
    private BigDecimal price;

    private String travelerId; // reference to Traveler
    private String flightId;   // reference to Flight
}
