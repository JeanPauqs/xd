package com.upc.proveedorespro.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProveedorDTO {
    private Long idProveedor;
    private String nombre;
    private LocalDate fechaInscripcion;
    private String direccion;
    private String telefono;
    private String email;
}
