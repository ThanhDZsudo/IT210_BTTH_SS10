package com.example.lab.custom_validator;

import com.example.lab.model.dto.BorrowRequestDto;
import com.example.lab.model.entity.MockDataStore;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CheckDateCollisionValidator implements ConstraintValidator<CheckDateCollision, BorrowRequestDto> {
    @Override
    public boolean isValid(BorrowRequestDto dto, ConstraintValidatorContext context) {
        if (dto.getEquipmentId() == null || dto.getReceiveDate() == null || dto.getReturnDate() == null) {
            return true;
        }
        for (BorrowRequestDto res : MockDataStore.reservations) {
            if (res.getEquipmentId().equals(dto.getEquipmentId())) {
                if (dto.getReceiveDate().isBefore(res.getReturnDate()) && res.getReceiveDate().isBefore(dto.getReturnDate())) {
                    return false;
                }
            }
        }
        return true;
    }
}