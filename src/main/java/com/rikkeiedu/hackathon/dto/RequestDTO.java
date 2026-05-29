package com.rikkeiedu.hackathon.dto;

import com.rikkeiedu.hackathon.entity.CarStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequestDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "model is not empty")
    private String model;

    @NotBlank(message = "brand is not empty")
    private String brand;

    @Positive(message = "Price must be bigger than 0")
    private Double price;

    @NotNull(message = "Status cant be null")
    @Enumerated(EnumType.STRING)
    private CarStatus carStatus;

    private Boolean isDelete = false;
}
