package com.example.lab.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = ValidDateRangeValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDateRange {
    String message() default "ngày trả phải sau ngày nhận";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}