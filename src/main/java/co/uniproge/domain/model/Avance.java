package co.uniproge.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public class Avance {

    private UUID id;
    private UUID proyectoId;
    private String descripcion;
    private LocalDate fechaRegistro;
    private double porcentaje;

    public Avance(UUID id, UUID proyectoId, String descripcion, LocalDate fechaRegistro, double porcentaje) {
        this.id = id;
        this.proyectoId = proyectoId;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.porcentaje = porcentaje;
    }

    public static Avance nuevo(UUID proyectoId, String descripcion, double porcentaje) {
        return new Avance(UUID.randomUUID(), proyectoId, descripcion, LocalDate.now(), porcentaje);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getProyectoId() {
        return proyectoId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public double getPorcentaje() {
        return porcentaje;
    }
}