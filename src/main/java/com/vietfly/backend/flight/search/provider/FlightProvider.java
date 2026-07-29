package com.vietfly.backend.flight.search.provider;

import com.vietfly.backend.flight.search.dto.request.SearchFlightRequest;
import com.vietfly.backend.flight.search.dto.response.SearchFlightResponse;

public interface FlightProvider {
    SearchFlightResponse search(SearchFlightRequest request);
}
