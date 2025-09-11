package com.alanlacan.RepuestosAutomotrices.controller;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.model.Factura;
import com.alanlacan.RepuestosAutomotrices.model.Repuesto;
import com.alanlacan.RepuestosAutomotrices.service.ClienteService;
import com.alanlacan.RepuestosAutomotrices.service.FacturaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public List<Factura> getAllFacturas(){

        return facturaService.getAllFacturas();
    }

    @GetMapping("/{codigoFactura}")
    public Factura getFacturaById(@PathVariable Integer codigoFactura){

        return facturaService.getFacturaById(codigoFactura);
    }

    @PostMapping
    public ResponseEntity<?> createFactura(@RequestBody Factura factura ){
        try {
            Factura nuevaFactura = facturaService.saveFactura(factura);
            return new ResponseEntity<>(nuevaFactura, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{codigoFactura}")
    public ResponseEntity<?>  updateFactura(@PathVariable Integer codigoFactura, @RequestBody Factura factura){
        try {
            Factura facturaActualizada = facturaService.updateFactura(codigoFactura, factura);
            return new ResponseEntity<>(facturaActualizada, HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{codigoFactura}")
    public ResponseEntity<String> deleteFactura(@PathVariable Integer codigoFactura) {
        if (facturaService.getFacturaById(codigoFactura) != null) {
            facturaService.deleteFactura(codigoFactura);
            return new ResponseEntity<>("La Factura  con Codigo Factura " + codigoFactura + " ha sido eliminada correctamente", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No se encontró una Factura con Codigo Factura " + codigoFactura, HttpStatus.NOT_FOUND);
        }
    }


}
