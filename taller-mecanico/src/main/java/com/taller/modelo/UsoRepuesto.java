package com.taller.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "uso_repuesto")
public class UsoRepuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uso_id")
    private Integer usoId;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mantenimiento_id", nullable = false)
    private Mantenimiento mantenimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "repuesto_id", nullable = false)
    private Repuesto repuesto;

    // Constructores
    public UsoRepuesto() {}

    public UsoRepuesto(Integer cantidad) {
        this.cantidad = cantidad;
    }

    // Método de negocio
    public BigDecimal calcularSubtotal() {
        if (repuesto == null || repuesto.getPrecioUnit() == null) return BigDecimal.ZERO;
        return repuesto.getPrecioUnit().multiply(BigDecimal.valueOf(this.cantidad));
    }

    // Getters y Setters
    public Integer getUsoId() { return usoId; }
    public void setUsoId(Integer usoId) { this.usoId = usoId; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public Mantenimiento getMantenimiento() { return mantenimiento; }
    public void setMantenimiento(Mantenimiento mantenimiento) { this.mantenimiento = mantenimiento; }

    public Repuesto getRepuesto() { return repuesto; }
    public void setRepuesto(Repuesto repuesto) { this.repuesto = repuesto; }
}
