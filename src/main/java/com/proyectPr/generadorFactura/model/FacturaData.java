package com.proyectPr.generadorFactura.model;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class FacturaData {
    private String code;
    private String name;
    private String last_name;
    private String telefono;
    private LocalDate fecha;
    private String email;
    private String direccion;
    private double total;
}
