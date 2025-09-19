package com.upc.proveedorespro.controllers;

import com.upc.proveedorespro.dto.ProveedorDTO;
import com.upc.proveedorespro.entidades.Proveedor;
import com.upc.proveedorespro.services.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProveedorController {
    @Autowired
    private ProveedorService proveedorService;

    @GetMapping("/email/{email}")
    public ProveedorDTO findByEmail(@PathVariable String email){
        return proveedorService.findByEmail(email);
    }

    @PostMapping("/proveedor")
    public ProveedorDTO registrar(@RequestBody ProveedorDTO proveedorDTO){ //wrapper
        return proveedorService.registrar(proveedorDTO);
    }

    @PutMapping("/proveedor")
    public Proveedor actualizar(@RequestBody Proveedor proveedor){
        return proveedorService.actualizar(proveedor);
    }

    @GetMapping("/proveedores")
    public List<ProveedorDTO> findAll(){
        return proveedorService.findAll();
    }

    @GetMapping("/proveedor/{id}")
    public Proveedor findById(@PathVariable Long id){
        return proveedorService.findById(id);
    }

    @GetMapping("/proveedores/nombre/{palabra}")
    public List<Proveedor> buscarPorNombrePalabraContenida(@PathVariable String palabra){
        return proveedorService.buscarPorNombrePalabraContenida(palabra);
    }

    @GetMapping("/proveedores/fechaInscripcion/{fechaInicio}/{fechaFin}")
    public List<Proveedor> buscarByFechaInscripcionBetween(@PathVariable LocalDate fechaInicio,
                                                        @PathVariable LocalDate fechaFin){
        return proveedorService.buscarByFechaInscripcionBetween(fechaInicio, fechaFin);
    }
}
