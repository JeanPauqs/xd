package com.upc.proveedorespro.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Proveedor {
    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProveedor;
    @Column(length = 100)
    private String nombre;
    private LocalDate fechaInscripcion;
    private String direccion;
    @Column(name = "TBL_TELEFONO")
    private String telefono;
    @Column(unique = true)
    private String email;

}
