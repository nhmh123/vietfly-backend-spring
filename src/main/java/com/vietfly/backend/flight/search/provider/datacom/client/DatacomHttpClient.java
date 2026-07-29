package com.vietfly.backend.flight.search.provider.datacom.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vietfly.backend.flight.search.provider.datacom.model.request.DatacomFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.model.response.DatacomFlightResponse;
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

    public DatacomFlightResponse searchFlights(DatacomFlightRequest providerRequest) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            log.info("DATACOM JSON: {}",
                    mapper.writeValueAsString(providerRequest));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return restClient
                .post()
                .uri("/api/flights/search")
                .body(providerRequest)
                .retrieve()
                .body(DatacomFlightResponse.class);
    }
}
