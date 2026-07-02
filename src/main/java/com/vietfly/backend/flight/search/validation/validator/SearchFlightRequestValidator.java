package com.vietfly.backend.flight.search.validation.validator;

import com.vietfly.backend.flight.search.dto.SearchFlightRequest;
import com.vietfly.backend.flight.search.validation.annotation.ValidSearchFlightRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SearchFlightRequestValidator implements ConstraintValidator<ValidSearchFlightRequest, SearchFlightRequest> {

    @Override
    public boolean isValid(SearchFlightRequest dto, ConstraintValidatorContext context) {
        if (dto == null) return true;

        boolean isValid = true;

        context.disableDefaultConstraintViolation();

        if ("round-trip".equals(dto.tripType()) && dto.returnDate() == null) {
            context.buildConstraintViolationWithTemplate("Return date is required for round-trip")
                    .addPropertyNode("returnDate")
                    .addConstraintViolation();
            isValid = false;
        }

        if ("one-way".equals(dto.tripType()) && dto.returnDate() != null) {
            context.buildConstraintViolationWithTemplate("Return date is not required for one-way")
                    .addPropertyNode("returnDate")
                    .addConstraintViolation();

            isValid = false;
        }

        if (dto.returnDate() != null && dto.departureDate() != null) {
            if (dto.departureDate().isAfter(dto.returnDate())) {
                context.buildConstraintViolationWithTemplate("Departure date must be before or equal return date")
                        .addPropertyNode("departureDate")
                        .addConstraintViolation();
                isValid = false;
            }
        }

        return isValid;
    }
}
