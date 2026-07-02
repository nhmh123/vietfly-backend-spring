package com.vietfly.backend.flight.search.provider.datacom.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.DatacomFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.DatacomFlightResponse;
import com.vietfly.backend.flight.search.provider.datacom.DatacomRequestMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class DatacomHttpClient {
    private final RestClient restClient;

    public DatacomHttpClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String searchFlights(SearchFlightRequest request) {
        DatacomFlightRequest datacomRequest = DatacomRequestMapper.mapToDatacom(request);
        try {
            ObjectMapper mapper = new ObjectMapper();
            log.info("DATACOM JSON: {}",
                    mapper.writeValueAsString(datacomRequest));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return restClient
                .post()
                .uri("/api/flights/search")
                .body(datacomRequest)
                .retrieve()
                .body(String.class);
    }
}
