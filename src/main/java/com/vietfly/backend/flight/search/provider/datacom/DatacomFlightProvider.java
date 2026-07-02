package com.vietfly.backend.flight.search.provider.datacom;

import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.provider.FlightProvider;
import com.vietfly.backend.flight.search.provider.datacom.client.DatacomHttpClient;
import org.springframework.stereotype.Component;

@Component
public class DatacomFlightProvider implements FlightProvider {
    private final DatacomHttpClient client;

    public DatacomFlightProvider(DatacomHttpClient client) {
        this.client = client;
    }

    @Override
    public String search(SearchFlightRequest request) {
        return client.searchFlights(request);
    }
}
