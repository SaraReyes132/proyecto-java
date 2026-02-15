package dto;

import java.io.Serializable;

public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private String cedula;
    private String correo;

    public Usuario(String nombre, String cedula, String correo) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.correo = correo;
    }

    public String obtenerNombre() { return nombre; }
    public String obtenerCedula() { return cedula; }
    public String obtenerCorreo() { return correo; }
}
