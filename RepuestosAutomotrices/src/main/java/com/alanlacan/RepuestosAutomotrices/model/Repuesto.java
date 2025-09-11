package com.alanlacan.RepuestosAutomotrices.model;

import jakarta.persistence.*;

@Entity
@Table(name="repuestos")
public class Repuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigoRepuesto;

    @Column(name="nombre")
    private String nombre ;

    @Column(name="marca")
    private String marca;

    @Column(name="modelo_vehiculo")
    private String modeloVehiculo;

    @Column(name="cantidad")
    private int cantidad;

    @Column(name="precio")
    private Double precio;

    public Integer getCodigoRepuesto() {
        return codigoRepuesto;
    }

    public void setCodigoRepuesto(Integer codigoRepuesto) {
        this.codigoRepuesto = codigoRepuesto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModeloVehiculo() {
        return modeloVehiculo;
    }

    public void setModeloVehiculo(String modeloVehiculo) {
        this.modeloVehiculo = modeloVehiculo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
