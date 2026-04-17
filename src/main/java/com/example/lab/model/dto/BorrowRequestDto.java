package com.example.lab.model.dto;

import com.example.lab.custom_validator.CheckDateCollision;
import com.example.lab.custom_validator.ValidDateRange;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@ValidDateRange
@CheckDateCollision
public class BorrowRequestDto {

    private String equipmentId;

    @NotBlank(message = "họ tên không được để trống")
    private String studentName;

    @NotBlank(message = "mã sinh viên không được để trống")
    private String studentId;

    @NotBlank(message = "email không được để trống")
    @Email(message = "email không đúng định dạng")
    private String email;

    @NotNull(message = "số lượng không được để trống")
    @Min(value = 1, message = "số lượng tối thiểu là 1")
    private Integer quantity;

    @NotNull(message = "ngày nhận không được để trống")
    @Future(message = "ngày nhận phải ở tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate receiveDate;

    @NotNull(message = "ngày trả không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate returnDate;

    @NotBlank(message = "lý do không được để trống")
    private String reason;

    public BorrowRequestDto() {}

    public String getEquipmentId() { return equipmentId; }
    public void setEquipmentId(String equipmentId) { this.equipmentId = equipmentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public LocalDate getReceiveDate() { return receiveDate; }
    public void setReceiveDate(LocalDate receiveDate) { this.receiveDate = receiveDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}