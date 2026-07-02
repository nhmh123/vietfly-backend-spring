package com.vietfly.backend.flight.search.dto;

import com.vietfly.backend.flight.search.model.Flight;

import java.util.List;

public record SearchFlightResponse(
        List<Flight> outboundFlights,
        List<Flight> inboundFlights
) {
}
