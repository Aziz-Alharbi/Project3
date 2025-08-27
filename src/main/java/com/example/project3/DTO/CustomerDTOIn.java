package com.example.project3.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTOIn {
    @NotNull(message = "userId is required")
    private Integer userId;


    @NotEmpty(message = "phone number should not be null")
    @Pattern(regexp = "05\\d{8}", message = "phone number must start with 05 and be 10 digits long")
    private String phoneNumber;
}
