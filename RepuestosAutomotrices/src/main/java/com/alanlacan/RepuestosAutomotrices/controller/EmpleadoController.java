package com.alanlacan.RepuestosAutomotrices.controller;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import com.alanlacan.RepuestosAutomotrices.service.ClienteService;
import com.alanlacan.RepuestosAutomotrices.service.EmpleadoService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public List<Empleado> getAllEmpleados(){

        return empleadoService.getAllEmpleados();
    }

    @GetMapping("/{codigoEmpleado}")
    public Empleado getEmpleadoById(@PathVariable Integer codigoEmpleado){

        return empleadoService.getEmpleadoById(codigoEmpleado);
    }

    @PostMapping
    public ResponseEntity<Object> createEmpleado(@RequestBody Empleado empleado ){
        try {
            Empleado createEmpleado = empleadoService.saveEmpleado(empleado);
            return new ResponseEntity<>(createEmpleado, HttpStatus.CREATED);
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{codigoEmpleado}")
    public ResponseEntity<?> updateEmpleado(@PathVariable Integer codigoEmpleado, @RequestBody Empleado empleado){
        try{
            Empleado updateEmpleado= empleadoService.updateEmpleado(codigoEmpleado, empleado);
            return new ResponseEntity<>(updateEmpleado, HttpStatus.OK);
        }catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{codigoEmpleado}")
    public ResponseEntity<String> deleteEmpleado(@PathVariable Integer codigoEmpleado) {
        if (empleadoService.getEmpleadoById(codigoEmpleado) != null) {
            empleadoService.deleteEmpleado(codigoEmpleado);
            return new ResponseEntity<>("El Empleado  con Codigo Empleado " + codigoEmpleado + " ha sido eliminado correctamente", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No se encontró un Empleado con Codigo Empleado " + codigoEmpleado, HttpStatus.NOT_FOUND);
        }
    }
}
