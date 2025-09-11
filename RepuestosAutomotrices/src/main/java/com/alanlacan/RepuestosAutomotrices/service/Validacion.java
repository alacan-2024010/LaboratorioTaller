package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Validacion {

    private static ClienteRepository clienteRepository;

    @Autowired
    public Validacion(ClienteRepository clienteRepository) {

        Validacion.clienteRepository = clienteRepository;
    }

    public String validarCliente(Cliente cliente) {
        //Lista de correos permitidos
        List<String> correosPermitidos = new ArrayList<>();
        correosPermitidos.add("gmail.com");
        correosPermitidos.add("outlook.com");
        correosPermitidos.add("hotmail.com");
        correosPermitidos.add("kinal.edu.gt");
        correosPermitidos.add("yahoo.com");


        if (clienteRepository.existsByCorreo(cliente.getCorreo())) {
            return "El correo electrónico " + cliente.getCorreo() + " ya esta usado en la base de datos";
        }


        //Validar los dominios de los correos
        String email = cliente.getCorreo();
        String dominio = email.substring(email.indexOf("@") + 1);
        if (!correosPermitidos.contains(dominio.toLowerCase())) {
            return "El dominio del correo electrónico no está permitido. Solo se aceptan: " + correosPermitidos;
        }

        return null;
    }

    public String deleteCliente(Integer codigoCliente){
        if (clienteRepository.existsById(codigoCliente)) {
            clienteRepository.deleteById(codigoCliente);
                return "El Cliente con Codigo Cliente " + codigoCliente + " ha sido eliminado correctamente";
        } else {
            return "No se encontró un Cliente con Codigo Cliente " + codigoCliente;
        }

    }
}
