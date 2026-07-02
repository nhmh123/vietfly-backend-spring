package com.vietfly.backend.flight.search.service;

import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.dto.SearchFlightResponse;
import com.vietfly.backend.flight.search.provider.FlightProvider;
import com.vietfly.backend.flight.search.provider.datacom.DatacomFlightResponse;
import com.vietfly.backend.flight.search.provider.datacom.DatacomResponseMapper;
import org.springframework.stereotype.Service;

@Service
public class SearchFlightService {
    private final FlightProvider provider;

    public SearchFlightService(FlightProvider provider) {
        this.provider = provider;
    }

    public String searchFlight(SearchFlightRequest request){
        String providerResponse  = provider.search(request);
//        SearchFlightResponse response = DatacomResponseMapper.toResponse(providerResponse);
        return providerResponse;
    }
}
