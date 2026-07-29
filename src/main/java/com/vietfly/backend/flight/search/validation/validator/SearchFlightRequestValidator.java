package com.vietfly.backend.flight.search.validation.validator;

import com.vietfly.backend.flight.search.dto.request.SearchFlightRequest;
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

        if (dto.adults() != null) {
            int adults = dto.adults();
            int children = dto.children() != null ? dto.children() : 0;
            int infants = dto.infants() != null ? dto.infants() : 0;
            int total = adults + children + infants;
            if (total > 9) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Total passengers cannot exceed 9")
                        .addPropertyNode("adults")
                        .addConstraintViolation();
                isValid = false;
            }
        }

        if(dto.infants() != null && dto.adults() != null){
            if (dto.infants() > dto.adults()) {
                context.buildConstraintViolationWithTemplate("Infants cannot exceed adults")
                        .addPropertyNode("infants")
                        .addConstraintViolation();
                isValid = false;
            }
        }

        return isValid;
    }
}
