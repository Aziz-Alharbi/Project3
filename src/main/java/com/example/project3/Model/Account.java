package com.example.project3.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "account number should not be null")
    @Pattern(regexp = "\\d{4}-\\d{4}-\\d{4}-\\d{4}", message = "account number must follow format XXXX-XXXX-XXXX-XXXX")
    @Column(columnDefinition = "varchar(19) not null unique")
    private String accountNumber;

    @NotNull(message = "balance should not be null")
    @PositiveOrZero(message = "balance must be non-negative")
    @Column(columnDefinition = "double not null")
    private Double balance;

    @NotNull(message = "isActive should not be null")
    @Column(columnDefinition = "boolean default false")
    private Boolean isActive = false;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private Customer customer;

}
