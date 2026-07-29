package com.vietfly.backend.flight.search.dto.response;

import java.util.List;

public record SearchFlightResponse(
        String session,
        List<FlightResponse> outboundFlights,
        List<FlightResponse> inboundFlights
) {
}
