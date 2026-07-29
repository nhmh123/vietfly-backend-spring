package com.vietfly.backend.flight.search.provider.datacom;

import com.vietfly.backend.flight.search.dto.request.SearchFlightRequest;
import com.vietfly.backend.flight.search.dto.response.SearchFlightResponse;
import com.vietfly.backend.flight.search.provider.FlightProvider;
import com.vietfly.backend.flight.search.provider.datacom.client.DatacomHttpClient;
import com.vietfly.backend.flight.search.provider.datacom.model.request.DatacomFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.model.response.DatacomFlightResponse;
import com.vietfly.backend.flight.search.provider.datacom.mapper.DatacomRequestMapper;
import com.vietfly.backend.flight.search.provider.datacom.mapper.DatacomResponseMapper;
import org.springframework.stereotype.Component;

@Component
public class DatacomFlightProvider implements FlightProvider {
    private final DatacomHttpClient client;

    public DatacomFlightProvider(DatacomHttpClient client) {
        this.client = client;
    }

    @Override
    public SearchFlightResponse search(SearchFlightRequest appRequest) {
        DatacomFlightRequest providerRequest = DatacomRequestMapper.mapToDatacom(appRequest);
        DatacomFlightResponse providerResponse = client.searchFlights(providerRequest);
        return DatacomResponseMapper.mapToApplication(providerResponse);
    }
}
