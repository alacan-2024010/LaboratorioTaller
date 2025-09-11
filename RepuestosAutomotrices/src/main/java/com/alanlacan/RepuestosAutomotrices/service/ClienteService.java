package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> getAllClientes();
    Cliente getClienteById(Integer codigoCliente);
    Cliente saveCliente(Cliente cliente);
    Cliente updateCliente(Integer codigoCliente, Cliente cliente);
    void deleteCliente(Integer codigoCliente);
}
