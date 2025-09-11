package com.alanlacan.RepuestosAutomotrices.repository;

import com.alanlacan.RepuestosAutomotrices.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {


}
