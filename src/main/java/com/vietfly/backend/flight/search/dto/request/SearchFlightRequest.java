package com.vietfly.backend.flight.search.dto.request;

import com.vietfly.backend.flight.search.validation.annotation.ValidSearchFlightRequest;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@ValidSearchFlightRequest
public record SearchFlightRequest(
        @NotBlank(message = "Trip type is required")
        @Pattern(
                regexp = "one-way|round-trip",
                message = "Trip type must be one-way or round-trip"
        )
        String tripType,

        @NotBlank(message = "Origin is required")
        @Size(min = 3, max = 3, message = "Origin must be exactly 3 characters")
        String origin,

        @NotBlank(message = "Destination is required")
        @Size(min = 3, max = 3, message = "Destination must be exactly 3 characters")
        String destination,

        @NotNull(message = "Departure date is required")
        @FutureOrPresent(message = "Departure date must be today or later")
        LocalDate departureDate,

        LocalDate returnDate,

        @NotNull(message = "Adults is required")
        @Min(value = 1, message = "At least one adult is required")
        @Max(value = 9, message = "Adults cannot exceed 9")
        Integer adults,

        @PositiveOrZero(message = "Children cannot be negative")
        Integer children,

        @PositiveOrZero(message = "Infants cannot be negative")
        Integer infants
) {
}
