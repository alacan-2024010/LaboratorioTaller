package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Repuesto;

import java.util.List;

public interface RepuestoService {

    List<Repuesto> getAllRepuestos();
    Repuesto getRepuestoById(Integer codigoRepuesto);
    Repuesto saveRepuesto(Repuesto repuesto);
    Repuesto updateRepuesto(Integer codigoRepuesto, Repuesto repuesto);
    void deleteRepuesto(Integer codigoRepuesto);
}
