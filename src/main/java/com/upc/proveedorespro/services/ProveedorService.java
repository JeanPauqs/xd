package com.upc.proveedorespro.services;

import com.upc.proveedorespro.dto.ProveedorDTO;
import com.upc.proveedorespro.entidades.Proveedor;
import com.upc.proveedorespro.interfaces.IProveedorServices;
import com.upc.proveedorespro.repositorios.ProveedorRepositorio;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProveedorService implements IProveedorServices {
    @Autowired
    private ProveedorRepositorio proveedorRepositorio;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Proveedor findById(Long id) {
        return proveedorRepositorio.findById(id).get();
    }

    @Override
    public ProveedorDTO registrar(ProveedorDTO proveedorDTO) {
        if (proveedorDTO.getIdProveedor()==null) {
            Proveedor proveedor = modelMapper.map(proveedorDTO, Proveedor.class);
            proveedorRepositorio.save(proveedor);//insert
            return modelMapper.map(proveedor, ProveedorDTO.class);
        }
        return null;
    }

    @Override
    public void borrar(int id) {

    }

    @Override
    public List<ProveedorDTO> findAll() {
        List<Proveedor> lista = proveedorRepositorio.findAll();//select * from
        return lista.stream().
                map(proveedor -> modelMapper.map(proveedor, ProveedorDTO.class)).
                toList();
    }

    @Override
    public Proveedor actualizar(Proveedor proveedor) {
        if (proveedorRepositorio.existsById(proveedor.getIdProveedor())) {
            return proveedorRepositorio.save(proveedor);//update
        }
        return null;
    }

    @Override
    public ProveedorDTO findByEmail(String email) {
        Proveedor proveedor = proveedorRepositorio.findByEmail(email);
        return modelMapper.map(proveedor, ProveedorDTO.class);
    }

    @Override
    public List<Proveedor> buscarPorNombrePalabraContenida(String palabra) {
        return proveedorRepositorio.findByNombreContaining(palabra);    }

    @Override
    public List<Proveedor> buscarByFechaInscripcionBetween(LocalDate fechaInicio, LocalDate fechaFin) {
        return proveedorRepositorio.findByFechaInscripcionBetween(fechaInicio, fechaFin);
    }
}
