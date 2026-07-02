package com.vietfly.backend.flight.search.model;

import java.time.LocalDateTime;

public record Segment(
        String flightNumber,
        String origin,
        String destination,
        LocalDateTime departureTime,
        LocalDateTime arrivalTime,
        Integer duration,
        String aircraft
) {
}
