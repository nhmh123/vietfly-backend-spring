package com.vietfly.backend.flight.search.service;

import com.vietfly.backend.flight.search.dto.request.SearchFlightRequest;
import com.vietfly.backend.flight.search.dto.response.SearchFlightResponse;
import com.vietfly.backend.flight.search.provider.FlightProvider;
import org.springframework.stereotype.Service;

@Service
public class SearchFlightService {
    private final FlightProvider provider;

    public SearchFlightService(FlightProvider provider) {
        this.provider = provider;
    }

    public SearchFlightResponse  searchFlight(SearchFlightRequest appRequest){
        return provider.search(appRequest);
    }
}
