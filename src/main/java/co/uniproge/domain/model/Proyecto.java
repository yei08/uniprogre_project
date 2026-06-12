package co.uniproge.domain.model;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

public class Proyecto {

    private UUID id;
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFinEstimada;
    private EstadoProyecto estado;
    private boolean activo;
    private final Set<UUID> investigadorIds = new LinkedHashSet<>();

    public Proyecto(UUID id, String nombre, String descripcion, LocalDate fechaInicio, LocalDate fechaFinEstimada,
                    EstadoProyecto estado, boolean activo, Set<UUID> investigadorIds) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFinEstimada = fechaFinEstimada;
        this.estado = estado;
        this.activo = activo;
        if (investigadorIds != null) {
            this.investigadorIds.addAll(investigadorIds);
        }
    }

    public static Proyecto nuevo(String nombre, String descripcion, LocalDate fechaInicio, LocalDate fechaFinEstimada) {
        return new Proyecto(UUID.randomUUID(), nombre, descripcion, fechaInicio, fechaFinEstimada, EstadoProyecto.ACTIVO, true, Set.of());
    }

    public void actualizar(String nombre, String descripcion, LocalDate fechaInicio, LocalDate fechaFinEstimada,
                           EstadoProyecto estado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFinEstimada = fechaFinEstimada;
        if (estado != null) {
            this.estado = estado;
        }
    }

    public void aprobar() {
        this.estado = EstadoProyecto.APROBADO;
    }

    public void eliminar() {
        this.activo = false;
    }

    public void asignarInvestigador(UUID investigadorId) {
        this.investigadorIds.add(investigadorId);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFinEstimada() {
        return fechaFinEstimada;
    }

    public EstadoProyecto getEstado() {
        return estado;
    }

    public boolean isActivo() {
        return activo;
    }

    public Set<UUID> getInvestigadorIds() {
        return Set.copyOf(investigadorIds);
    }
}