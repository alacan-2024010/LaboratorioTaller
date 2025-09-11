package com.alanlacan.RepuestosAutomotrices.controller;

import com.alanlacan.RepuestosAutomotrices.model.Repuesto;
import com.alanlacan.RepuestosAutomotrices.service.RepuestoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/repuestos")
public class RepuestoController {

    private final RepuestoService repuestoService;

    public RepuestoController(RepuestoService repuestoService) {
        this.repuestoService = repuestoService;
    }

    @GetMapping
    public List<Repuesto> getAllRepuestos(){
        return repuestoService.getAllRepuestos();
    }

    @GetMapping("/{codigoRepuesto}")
    public Repuesto getRepuestoById(@PathVariable Integer codigoRepuesto){
        return repuestoService.getRepuestoById(codigoRepuesto);
    }

    @PostMapping
    public Repuesto createRepuesto(@RequestBody Repuesto repuesto ){
        return repuestoService.saveRepuesto(repuesto);
    }

    @PutMapping("/{codigoRepuesto}")
    public Repuesto updateRepuesto(@PathVariable Integer codigoRepuesto, @RequestBody Repuesto repuesto){
        return repuestoService.updateRepuesto(codigoRepuesto, repuesto);
    }

    @DeleteMapping("/{codigoRepuesto}")
    public ResponseEntity<String> deleteRepuesto(@PathVariable Integer codigoRepuesto) {
        if (repuestoService.getRepuestoById(codigoRepuesto) != null) {
            repuestoService.deleteRepuesto(codigoRepuesto);
            return new ResponseEntity<>("El Repuesto  con Codigo Repuesto " + codigoRepuesto + " ha sido eliminado correctamente", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No se encontró un Repuesto con Codigo Repuesto " + codigoRepuesto, HttpStatus.NOT_FOUND);
        }
    }
}

