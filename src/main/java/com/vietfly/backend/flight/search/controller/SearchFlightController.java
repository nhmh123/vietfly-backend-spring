package com.vietfly.backend.flight.search.controller;

import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/flights")
public class SearchFlightController {
    @PostMapping("/search")
    public SearchFlightRequest search(
            @Valid @RequestBody SearchFlightRequest dto
    ) {
        return dto;
    }
}
