package com.alanlacan.RepuestosAutomotrices.repository;

import com.alanlacan.RepuestosAutomotrices.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado,Integer> {
    boolean existsByCorreo(String correo);
    boolean existsByTelefono(String telefono);
}
