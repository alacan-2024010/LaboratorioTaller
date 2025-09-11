package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import com.alanlacan.RepuestosAutomotrices.model.Factura;
import com.alanlacan.RepuestosAutomotrices.repository.ClienteRepository;
import com.alanlacan.RepuestosAutomotrices.repository.EmpleadoRepository;
import com.alanlacan.RepuestosAutomotrices.repository.FacturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FacturaServiceImplements implements FacturaService {
    private final FacturaRepository facturaRepository;
    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;
    public FacturaServiceImplements(FacturaRepository facturaRepository, ClienteRepository clienteRepository, EmpleadoRepository empleadoRepository) {
        this.facturaRepository = facturaRepository;
        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
    }


    @Override
    public List<Factura> getAllFacturas() {
        return facturaRepository.findAll();
    }

    @Override
    public Factura getFacturaById(Integer codigoFactura) {
        return facturaRepository.findById(codigoFactura).orElse(null);
    }

    @Override
    public Factura saveFactura(Factura factura) {
        Cliente cliente = clienteRepository.findById(factura.getCliente().getCodigoCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Empleado empleado = empleadoRepository.findById(factura.getEmpleado().getCodigoEmpleado())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        factura.setCliente(cliente);
        factura.setEmpleado(empleado);
        return facturaRepository.save(factura);
    }

    @Override
    public Factura updateFactura(Integer codigoFactura, Factura factura) {
        Factura actualizar = facturaRepository.findById(codigoFactura).orElse(null);
        if (actualizar != null){
            actualizar.setFecha(actualizar.getFecha());
            actualizar.setTotal(actualizar.getTotal());
            Cliente cliente = clienteRepository.findById(factura.getCliente().getCodigoCliente())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

            Empleado empleado = empleadoRepository.findById(factura.getEmpleado().getCodigoEmpleado())
                    .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
            factura.setCliente(cliente);
            factura.setEmpleado(empleado);
            return facturaRepository.save(actualizar);
        }

        return null;
    }

    @Override
    public void deleteFactura(Integer codigoFactura) {
        facturaRepository.deleteById(codigoFactura);
    }
}
