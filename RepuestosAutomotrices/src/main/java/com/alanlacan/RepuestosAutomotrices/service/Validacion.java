package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import com.alanlacan.RepuestosAutomotrices.repository.ClienteRepository;
import com.alanlacan.RepuestosAutomotrices.repository.EmpleadoRepository;
import com.alanlacan.RepuestosAutomotrices.repository.FacturaRepository;
import com.alanlacan.RepuestosAutomotrices.repository.RepuestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Validacion {

    static ClienteRepository clienteRepository;
    private static EmpleadoRepository empleadoRepository;
    private static RepuestoRepository repuestoRepository;
    private static FacturaRepository facturaRepository;
    @Autowired
    public Validacion(ClienteRepository clienteRepository,EmpleadoRepository empleadoRepository,RepuestoRepository repuestoRepository, FacturaRepository facturaRepository) {

        Validacion.clienteRepository = clienteRepository;
        Validacion.empleadoRepository = empleadoRepository;
        Validacion.repuestoRepository=repuestoRepository;
        Validacion.facturaRepository=facturaRepository;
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

    public String validarEmpleado(Empleado empleado) {
        List<String> correosEmpleados = new ArrayList<>();
        correosEmpleados.add("ventarespuestos.gt");
        if (empleadoRepository.existsByCorreo(empleado.getCorreo())) {
            return "El correo electrónico " + empleado.getCorreo() + " ya existe en la base de datos";
        }

        //Validar los dominios de los correos
        String email = empleado.getCorreo();
        String dominio = email.substring(email.indexOf("@") + 1);
        if (!correosEmpleados.contains(dominio.toLowerCase())) {
            return "El dominio del correo electrónico no está permitido. Solo se aceptan: " + correosEmpleados;
        }

        if (empleado.getTelefono().length() > 8) {
            return "El número de teléfono no puede tener más de 8 caracteres";
        }
        return null;

    }

    public String deleteEmpleado(Integer codigoEmpleado){
        if (empleadoRepository.existsById(codigoEmpleado)) {
            empleadoRepository.deleteById(codigoEmpleado);
            return "El Empleado con Codigo Empleado " + codigoEmpleado + " ha sido eliminado correctamente";
        } else {
            return "No se encontró un Empleado con Codigo Empleado " + codigoEmpleado;
        }

    }

    public String deleteRepuesto(Integer codigoRepuesto){
        if (repuestoRepository.existsById(codigoRepuesto)) {
            repuestoRepository.deleteById(codigoRepuesto);
            return "El Repuesto con Codigo Repuesto " + codigoRepuesto + " ha sido eliminado correctamente";
        } else {
            return "No se encontró un Repuesto con Codigo Repuesto " + codigoRepuesto;
        }

    }

    public String deleteFactura(Integer codigoFactura){
        if (facturaRepository.existsById(codigoFactura)) {
            facturaRepository.deleteById(codigoFactura);
            return "La Factura con Codigo Factura " + codigoFactura + " ha sido eliminada correctamente";
        } else {
            return "No se encontró una Factura con Codigo Factura " + codigoFactura;
        }

    }
}
