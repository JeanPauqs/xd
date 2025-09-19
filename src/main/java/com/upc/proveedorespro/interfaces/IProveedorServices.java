package com.upc.proveedorespro.interfaces;

import com.upc.proveedorespro.dto.ProveedorDTO;
import com.upc.proveedorespro.entidades.Proveedor;

import java.time.LocalDate;
import java.util.List;

public interface IProveedorServices {
    public Proveedor findById(Long id);
    public ProveedorDTO registrar(ProveedorDTO proveedorDTO);
    public void borrar(int id);
    public List<ProveedorDTO> findAll();
    public Proveedor actualizar(Proveedor proveedor);
    public ProveedorDTO findByEmail(String email);
    public List<Proveedor> buscarPorNombrePalabraContenida(String palabra);
    public List<Proveedor> buscarByFechaInscripcionBetween(LocalDate fechaInicio, LocalDate fechaFin);
}
