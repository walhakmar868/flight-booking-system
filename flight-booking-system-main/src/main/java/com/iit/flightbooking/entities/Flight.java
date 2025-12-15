package com.iit.flightbooking.entities;

import com.iit.flightbooking.enums.FlightStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.AssertTrue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Flight {

    private String id;

    @NotBlank
    private String company;

    @NotBlank
    private String code;

    @NotBlank
    private String origin;

    @NotBlank
    private String destination;

    @NotNull
    private LocalDateTime departureTime;

    @NotNull
    private LocalDateTime arrivalTime;

    @Positive
    private Integer totalSeats;

    @NotNull
    private FlightStatus flightStatus;

    private Integer delayMinutes;
    private LocalDateTime newDepartureTime;

    private List<String> ticketIds;

    @AssertTrue(message = "departureTime must be BEFORE arrivalTime")
    public boolean isDepartureBeforeArrival() {
        return departureTime == null || arrivalTime == null || departureTime.isBefore(arrivalTime);
    }
}
