package com.taller.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "repuesto")
public class Repuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "repuesto_id")
    private Integer repuestoId;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "precio_unit", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnit;

    @OneToMany(mappedBy = "repuesto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<UsoRepuesto> usoRepuestos;

    // Constructores
    public Repuesto() {}

    public Repuesto(String nombre, Integer stock, BigDecimal precioUnit) {
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnit = precioUnit;
    }

    // Método de negocio
    public void descontarStock(Integer cantidad) {
        if (this.stock < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente para el repuesto: " + this.nombre);
        }
        this.stock -= cantidad;
    }

    // Getters y Setters
    public Integer getRepuestoId() { return repuestoId; }
    public void setRepuestoId(Integer repuestoId) { this.repuestoId = repuestoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public BigDecimal getPrecioUnit() { return precioUnit; }
    public void setPrecioUnit(BigDecimal precioUnit) { this.precioUnit = precioUnit; }

    public List<UsoRepuesto> getUsoRepuestos() { return usoRepuestos; }
    public void setUsoRepuestos(List<UsoRepuesto> usoRepuestos) { this.usoRepuestos = usoRepuestos; }
}
