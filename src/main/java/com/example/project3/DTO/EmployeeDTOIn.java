package com.example.project3.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTOIn {

    @NotNull(message = "userId is required")
    private Integer userId;

    @NotNull(message = "position is required")
    private String position;

    @NotNull(message = "salary is required")
    @Positive(message = "salary must be positive")
    private Double salary;
}
