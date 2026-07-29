package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TaxDetail(
        @JsonProperty("Code")
        String code,          // VAT, PSC, ...

        @JsonProperty("Amount")
        Double amount,

        @JsonProperty("Name")
        String name
) {
}
