package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.repository.ClienteRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class ClienteServiceImplements implements ClienteService{

    private final ClienteRepository clienteRepository;
    private final Validacion validacion;

    public ClienteServiceImplements(ClienteRepository clienteRepository, Validacion validacion) {
        this.clienteRepository = clienteRepository;
        this.validacion = validacion;
    }

    @Override
    public List<Cliente> getAllClientes() {

        return clienteRepository.findAll();
    }

    @Override
    public Cliente getClienteById(Integer codigoCliente) {
        return clienteRepository.findById(codigoCliente).orElse(null);
    }

    @Override
    public Cliente saveCliente(Cliente cliente) {
        String mensaje = validacion.validarCliente(cliente);
        if (mensaje != null) {
            throw new DataIntegrityViolationException(mensaje);
        }

        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente updateCliente(Integer codigoCliente, Cliente cliente) {
        Cliente existCliente = clienteRepository.findById(codigoCliente).orElse(null);
        if (existCliente !=null){
            existCliente.setNombre(cliente.getNombre());
            existCliente.setApellido(cliente.getApellido());
            existCliente.setCorreo(cliente.getCorreo());

            String mensaje = validacion.validarCliente(existCliente);
            if (mensaje != null) {
                throw new DataIntegrityViolationException(mensaje);
            }
            return clienteRepository.save(existCliente);
        }

        return null;
    }

    @Override
    public void deleteCliente(Integer codigoCliente) {

        clienteRepository.deleteById(codigoCliente);
    }


}
