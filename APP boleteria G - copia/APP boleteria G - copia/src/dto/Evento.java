package dto;

import java.io.Serializable;

public class Evento implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private String fecha;
    private String hora;
    private String lugar;
    private String patrocinador;
    private int boletasZonaA;
    private int boletasZonaB;
    private int boletasZonaC;

    public String obtenerNombre() { return nombre; }
    public void establecerNombre(String nombre) { this.nombre = nombre; }

    public String obtenerFecha() { return fecha; }
    public void establecerFecha(String fecha) { this.fecha = fecha; }

    public String obtenerHora() { return hora; }
    public void establecerHora(String hora) { this.hora = hora; }

    public String obtenerLugar() { return lugar; }
    public void establecerLugar(String lugar) { this.lugar = lugar; }

    public String obtenerPatrocinador() { return patrocinador; }
    public void establecerPatrocinador(String patrocinador) { this.patrocinador = patrocinador; }

    public int obtenerBoletasZonaA() { return boletasZonaA; }
    public void establecerBoletasZonaA(int cant) { boletasZonaA = cant; }

    public int obtenerBoletasZonaB() { return boletasZonaB; }
    public void establecerBoletasZonaB(int cant) { boletasZonaB = cant; }

    public int obtenerBoletasZonaC() { return boletasZonaC; }
    public void establecerBoletasZonaC(int cant) { boletasZonaC = cant; }
}
