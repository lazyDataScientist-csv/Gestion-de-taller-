package com.taller.modelo;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "mecanico")
public class Mecanico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mecanico_id")
    private Integer mecanicoId;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "especialidad", length = 100)
    private String especialidad;

    @Column(name = "nivel_experiencia", length = 50)
    private String nivelExperiencia;

    @OneToMany(mappedBy = "mecanico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Asignacion> asignaciones;

    // Constructores
    public Mecanico() {}

    public Mecanico(String nombre, String especialidad, String nivelExperiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.nivelExperiencia = nivelExperiencia;
    }

    // Métodos de negocio
    public void registrarServicio(Mantenimiento mantenimiento) {
        // Lógica para registrar el servicio en el mantenimiento dado
    }

    public void recibirAsignacion(Asignacion asignacion) {
        asignacion.setMecanico(this);
        this.asignaciones.add(asignacion);
    }

    // Getters y Setters
    public Integer getMecanicoId() { return mecanicoId; }
    public void setMecanicoId(Integer mecanicoId) { this.mecanicoId = mecanicoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getNivelExperiencia() { return nivelExperiencia; }
    public void setNivelExperiencia(String nivelExperiencia) { this.nivelExperiencia = nivelExperiencia; }

    public List<Asignacion> getAsignaciones() { return asignaciones; }
    public void setAsignaciones(List<Asignacion> asignaciones) { this.asignaciones = asignaciones; }
}
