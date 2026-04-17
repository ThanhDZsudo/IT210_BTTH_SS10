package com.example.lab.custom_validator;

import com.example.lab.model.dto.BorrowRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidDateRangeValidator implements ConstraintValidator<ValidDateRange, BorrowRequestDto> {
    @Override
    public boolean isValid(BorrowRequestDto dto, ConstraintValidatorContext context) {
        if (dto.getReceiveDate() == null || dto.getReturnDate() == null) {
            return true;
        }
        return dto.getReturnDate().isAfter(dto.getReceiveDate());
    }
}