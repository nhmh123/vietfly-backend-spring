package com.vietfly.backend.flight.search.validation.annotation;

import com.vietfly.backend.flight.search.validation.validator.SearchFlightRequestValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = SearchFlightRequestValidator.class)
public @interface ValidSearchFlightRequest {
    String message() default "Invalid search flight request";
    Class<?> [] groups() default{};
    Class<? extends Payload>[] payload() default {};
}
