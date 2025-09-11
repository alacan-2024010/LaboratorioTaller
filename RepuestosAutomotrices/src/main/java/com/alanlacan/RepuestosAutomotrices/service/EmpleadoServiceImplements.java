package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import com.alanlacan.RepuestosAutomotrices.repository.EmpleadoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServiceImplements implements EmpleadoService{

    private final EmpleadoRepository empleadoRepository;
    private final Validacion validacion;

    public EmpleadoServiceImplements(EmpleadoRepository empleadoRepository, Validacion validacion) {
        this.empleadoRepository = empleadoRepository;
        this.validacion = validacion;
    }

    @Override
    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    @Override
    public Empleado getEmpleadoById(Integer codigoEmpleado) {
        return empleadoRepository.findById(codigoEmpleado).orElse(null);
    }

    @Override
    public Empleado saveEmpleado(Empleado empleado) {
        String mensaje = validacion.validarEmpleado(empleado);
        if (mensaje != null) {
            throw new DataIntegrityViolationException(mensaje);
        }
        return empleadoRepository.save(empleado);
    }

    @Override
    public Empleado updateEmpleado(Integer codigoEmpleado, Empleado empleado) {
        Empleado actualizar = empleadoRepository.findById(codigoEmpleado).orElse(null);
        if (actualizar != null){
            actualizar.setNombre(empleado.getNombre());
            actualizar.setApellido(empleado.getApellido());
            actualizar.setPuesto(empleado.getPuesto());
            actualizar.setTelefono(empleado.getTelefono());
            actualizar.setCorreo(empleado.getCorreo());

            String mensaje = validacion.validarEmpleado(actualizar);
            if (mensaje != null){
                throw new DataIntegrityViolationException(mensaje);
            }
            return empleadoRepository.save(actualizar);

        }
        return null;
    }

    @Override
    public void deleteEmpleado(Integer codigoEmpleado) {
        empleadoRepository.deleteById(codigoEmpleado);
    }
}
