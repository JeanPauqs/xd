package com.upc.proveedorespro.repositorios;

import com.upc.proveedorespro.entidades.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ProveedorRepositorio extends JpaRepository<Proveedor, Long> {
   Proveedor findByEmail(String email); // Query method de Spring Data JPA
   List<Proveedor> findByNombreContaining(String palabra);
   List<Proveedor> findByFechaInscripcionBetween(LocalDate fechaInicio, LocalDate fechaFin);

   @Query("SELECT p FROM Proveedor p WHERE p.email = :email") // Query JPA
   Proveedor buscarPorEmail(@Param("email") String email); // Query method personalizado

}
