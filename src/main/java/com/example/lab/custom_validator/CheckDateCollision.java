package com.example.lab.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = CheckDateCollisionValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface CheckDateCollision {
    String message() default "thiết bị đã được mượn trong thời gian này";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}