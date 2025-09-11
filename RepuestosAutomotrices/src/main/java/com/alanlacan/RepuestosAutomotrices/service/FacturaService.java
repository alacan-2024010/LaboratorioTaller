package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Factura;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface FacturaService {

    List<Factura> getAllFacturas();
    Factura getFacturaById(Integer codigoFactura);
    Factura saveFactura(Factura factura);
    Factura updateFactura(Integer codigoFactura, Factura factura);
    void deleteFactura(Integer codigoFactura);


}
