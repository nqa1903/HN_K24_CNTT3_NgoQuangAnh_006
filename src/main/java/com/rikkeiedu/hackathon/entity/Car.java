package com.rikkeiedu.hackathon.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "cars")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String model;

    private String brand;

    private Double price;

    private Boolean isDelete=false;

    @Enumerated(EnumType.STRING)
    private CarStatus carStatus;
}
