package com.alanlacan.RepuestosAutomotrices.service;

import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface EmpleadoService {
    List<Empleado> getAllEmpleados();
    Empleado getEmpleadoById( Integer codigoEmpleado );
    Empleado saveEmpleado(Empleado empleado);
    Empleado updateEmpleado(Integer codigoEmpleado, Empleado empleado);
    void deleteEmpleado(Integer codigoEmpleado);
}
