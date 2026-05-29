package com.rikkeiedu.hackathon.dto;

import com.rikkeiedu.hackathon.entity.CarStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDTO {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

    private String model;

    private String brand;

    private Double price;

    private Boolean isDelete = false;

    @Enumerated(EnumType.STRING)
    private CarStatus carStatus;
}
