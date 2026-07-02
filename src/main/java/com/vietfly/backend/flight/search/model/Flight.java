package com.vietfly.backend.flight.search.model;

import java.math.BigDecimal;
import java.util.List;

public record Flight(
        String optionId,
        String airline,
        String airlineCode,
        BigDecimal totalFare,
        String currency,
        Boolean refundable,
        Integer stopNum,
        List<Segment> segments
        ) {
}
