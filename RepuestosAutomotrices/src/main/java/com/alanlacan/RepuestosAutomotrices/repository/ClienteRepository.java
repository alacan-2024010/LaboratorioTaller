package com.alanlacan.RepuestosAutomotrices.repository;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    boolean existsByCorreo(String correo);
}
