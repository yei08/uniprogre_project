package co.uniproge.domain.model;

import java.util.UUID;

public class Investigador {

    private UUID id;
    private String nombre;
    private String cedula;
    private String correo;
    private RolInvestigador rol;

    public Investigador(UUID id, String nombre, String cedula, String correo, RolInvestigador rol) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.correo = correo;
        this.rol = rol;
    }

    public static Investigador nuevo(String nombre, String cedula, String correo, RolInvestigador rol) {
        return new Investigador(UUID.randomUUID(), nombre, cedula, correo, rol);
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

    public String getCedula() {
        return cedula;
    }

    public String getCorreo() {
        return correo;
    }

    public RolInvestigador getRol() {
        return rol;
    }
}