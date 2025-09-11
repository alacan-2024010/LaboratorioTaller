package com.alanlacan.RepuestosAutomotrices.controller;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.service.ClienteService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> getAllClientes(){

        return clienteService.getAllClientes();
    }

    @GetMapping("/{codigoCliente}")
    public Cliente getClienteById(@PathVariable Integer codigoCliente){

        return clienteService.getClienteById(codigoCliente);
    }

    @PostMapping
    public ResponseEntity<Object> createCliente(@RequestBody Cliente cliente ){
        try {
            Cliente createdCliente = clienteService.saveCliente(cliente);
            return new ResponseEntity<>(createdCliente, HttpStatus.CREATED);
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{codigoCliente}")
    public ResponseEntity<?> updateCliente(@PathVariable Integer codigoCliente, @RequestBody Cliente cliente){
        try{
            Cliente updateCliente= clienteService.updateCliente(codigoCliente, cliente);
            return new ResponseEntity<>(updateCliente, HttpStatus.OK);
        }catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{codigoCliente}")
    public ResponseEntity<String> deleteCliente(@PathVariable Integer codigoCliente) {
        if (clienteService.getClienteById(codigoCliente) != null) {
            clienteService.deleteCliente(codigoCliente);
            return new ResponseEntity<>("El Cliente  con Codigo Cliente " + codigoCliente + " ha sido eliminado correctamente", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No se encontró un Cliente con Codigo Cliente " + codigoCliente, HttpStatus.NOT_FOUND);
        }
    }
}

