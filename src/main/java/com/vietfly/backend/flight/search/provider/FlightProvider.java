package com.vietfly.backend.flight.search.provider;

import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.DatacomFlightResponse;

public interface FlightProvider {
    String search(SearchFlightRequest request);
}
