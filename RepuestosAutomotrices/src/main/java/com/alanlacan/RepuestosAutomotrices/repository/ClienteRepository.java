package com.alanlacan.RepuestosAutomotrices.repository;

import com.alanlacan.RepuestosAutomotrices.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    boolean existsByCorreo(String correo);
}
