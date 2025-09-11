package com.alanlacan.RepuestosAutomotrices.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigoFactura;

    @Column(name="fecha")
    private Date fecha;

    @Column(name="total")
    private Double total;

    @ManyToOne
    @JoinColumn(name="codigo_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name="codigo_empleado")
    private Empleado empleado;

    public Integer getCodigoFactura() {
        return codigoFactura;
    }

    public void setCodigoFactura(Integer codigoFactura) {
        this.codigoFactura = codigoFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}
