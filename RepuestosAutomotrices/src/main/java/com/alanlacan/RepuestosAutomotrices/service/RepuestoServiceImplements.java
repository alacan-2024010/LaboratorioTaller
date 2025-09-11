package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Repuesto;
import com.alanlacan.RepuestosAutomotrices.repository.RepuestoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepuestoServiceImplements implements  RepuestoService{
    private final RepuestoRepository repuestoRepository;

    public RepuestoServiceImplements(RepuestoRepository repuestoRepository) {
        this.repuestoRepository = repuestoRepository;
    }

    @Override
    public List<Repuesto> getAllRepuestos() {
        return repuestoRepository.findAll();
    }

    @Override
    public Repuesto getRepuestoById(Integer codigoRepuesto) {
        return repuestoRepository.findById(codigoRepuesto).orElse(null);
    }

    @Override
    public Repuesto saveRepuesto(Repuesto repuesto) {
        return repuestoRepository.save(repuesto);
    }

    @Override
    public Repuesto updateRepuesto(Integer codigoRepuesto, Repuesto repuesto) {
        Repuesto actualizar = repuestoRepository.findById(codigoRepuesto).orElse(null);
        if (actualizar != null){
            actualizar.setNombre(repuesto.getNombre());
            actualizar.setMarca(repuesto.getMarca());
            actualizar.setModeloVehiculo(repuesto.getModeloVehiculo());
            actualizar.setCantidad(repuesto.getCantidad());
            actualizar.setPrecio(repuesto.getPrecio());

            return repuestoRepository.save(actualizar);
        }

        return null;
    }

    @Override
    public void deleteRepuesto(Integer codigoRepuesto) {
         repuestoRepository.deleteById(codigoRepuesto);
    }
}
