package com.devwizzy.thymeleaf.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NonNull;

import java.time.Year;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Product Type can not be null")
    private ProductType productType;

    @NotBlank(message = "brand can not be null")
    private String brand;

    @NotBlank(message = "model can not be null")
    private String model;

    @NotNull(message = "Price can not be null")
    @Positive
    private Double price;

    @NotNull(message = "Year can not be null")
    private Year year;

}
