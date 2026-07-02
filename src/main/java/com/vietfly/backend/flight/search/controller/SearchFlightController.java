package com.vietfly.backend.flight.search.controller;

import com.vietfly.backend.common.response.ApiResponse;
import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.dto.SearchFlightResponse;
import com.vietfly.backend.flight.search.provider.datacom.DatacomFlightResponse;
import com.vietfly.backend.flight.search.service.SearchFlightService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/flights")
public class SearchFlightController {
    private final SearchFlightService service;

    public SearchFlightController(SearchFlightService service) {
        this.service = service;
    }

    @PostMapping("/search")
    public ApiResponse<String> search (@Valid @RequestBody SearchFlightRequest dto){
        return ApiResponse.success(service.searchFlight(dto));
    }
}
