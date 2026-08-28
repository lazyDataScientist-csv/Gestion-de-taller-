package com.taller.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pago_id")
    private Integer pagoId;

    @Column(name = "metodo", nullable = false, length = 50)
    private String metodo;

    @Column(name = "estado", nullable = false, length = 30)
    private String estado;

    @Column(name = "fecha_pago", nullable = false)
    private LocalDateTime fechaPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factura_id", nullable = false)
    private Factura factura;

    // Constructores
    public Pago() {}

    public Pago(String metodo, String estado, LocalDateTime fechaPago) {
        this.metodo = metodo;
        this.estado = estado;
        this.fechaPago = fechaPago;
    }

    // Método de negocio
    public boolean procesarPago() {
        if ("PENDIENTE".equals(this.estado)) {
            this.estado = "PROCESADO";
            return true;
        }
        return false;
    }

    // Getters y Setters
    public Integer getPagoId() { return pagoId; }
    public void setPagoId(Integer pagoId) { this.pagoId = pagoId; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }

    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }
}
