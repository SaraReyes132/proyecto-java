package logic;

import dto.*;

import java.io.*;
import java.util.*;

public class SistemaBoleteria {

    private List<Evento> eventos;
    private List<Compra> compras;
    private Usuario usuarioActual;
    private int horasLimite = 24;

    public SistemaBoleteria() {
        eventos = new ArrayList<>();
        compras = new ArrayList<>();
        cargarConfiguracion();
        cargarDatos();
        verificarExpiracion();
    }

    private void cargarConfiguracion() {
        Properties p = new Properties();
        try (InputStream is = new FileInputStream("config.properties")) {
            p.load(is);
            horasLimite = Integer.parseInt(
                    p.getProperty("tiempo.reserva", "24"));
        } catch (IOException e) {
            try {
                p.setProperty("tiempo.reserva", "24");
                p.store(new FileOutputStream("config.properties"), null);
            } catch (IOException ex) {}
        }
    }

    public void verificarExpiracion() {
        long ahora = System.currentTimeMillis();
        long limite = horasLimite * 3600000L;

        for (Compra c : compras) {
            if (c.obtenerEstado().equals("Reservada") &&
                    ahora - c.obtenerTimestampReserva() > limite) {

                c.establecerEstado("Cancelada");
                Evento ev = buscarEvento(c.obtenerNombreEvento());
                if (ev != null) devolverBoletas(ev, c);
            }
        }
    }

    public void registrarEvento(Evento e) {
        eventos.add(e);
        guardarDatos();
    }

    public void registrarCompra(Compra c) {
        verificarExpiracion();
        Evento ev = buscarEvento(c.obtenerNombreEvento());
        if (ev == null) return;

        int disponibles = 0;
        if (c.obtenerZona().equals("Zona A"))
            disponibles = ev.obtenerBoletasZonaA();
        if (c.obtenerZona().equals("Zona B"))
            disponibles = ev.obtenerBoletasZonaB();
        if (c.obtenerZona().equals("Zona C"))
            disponibles = ev.obtenerBoletasZonaC();

        if (c.obtenerNumeroBoletas() > disponibles) return;

        descontarBoletas(ev, c);
        c.establecerUbicaciones(
                generarUbicaciones(c.obtenerZona(),
                        c.obtenerNumeroBoletas()));

        compras.add(c);
        guardarDatos();
    }

    private void descontarBoletas(Evento ev, Compra c) {
        if (c.obtenerZona().equals("Zona A"))
            ev.establecerBoletasZonaA(
                    ev.obtenerBoletasZonaA() - c.obtenerNumeroBoletas());

        if (c.obtenerZona().equals("Zona B"))
            ev.establecerBoletasZonaB(
                    ev.obtenerBoletasZonaB() - c.obtenerNumeroBoletas());

        if (c.obtenerZona().equals("Zona C"))
            ev.establecerBoletasZonaC(
                    ev.obtenerBoletasZonaC() - c.obtenerNumeroBoletas());
    }

    private void devolverBoletas(Evento ev, Compra c) {
        if (c.obtenerZona().equals("Zona A"))
            ev.establecerBoletasZonaA(
                    ev.obtenerBoletasZonaA() + c.obtenerNumeroBoletas());

        if (c.obtenerZona().equals("Zona B"))
            ev.establecerBoletasZonaB(
                    ev.obtenerBoletasZonaB() + c.obtenerNumeroBoletas());

        if (c.obtenerZona().equals("Zona C"))
            ev.establecerBoletasZonaC(
                    ev.obtenerBoletasZonaC() + c.obtenerNumeroBoletas());
    }

    private String generarUbicaciones(String zona, int cantidad) {
        String pref = zona.equals("Zona A") ? "A" :
                zona.equals("Zona B") ? "B" : "C";

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= cantidad; i++) {
            sb.append(pref).append(i);
            if (i < cantidad) sb.append(",");
        }
        return sb.toString();
    }

    private Evento buscarEvento(String nombre) {
        for (Evento e : eventos)
            if (e.obtenerNombre().equals(nombre))
                return e;
        return null;
    }

    public Compra buscarReservaPorCedula(String cedula) {
        verificarExpiracion();
        for (Compra c : compras)
            if (c.obtenerCedulaComprador().equals(cedula) &&
                    c.obtenerEstado().equals("Reservada"))
                return c;
        return null;
    }

    public void guardarDatos() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream("datos.dat"))) {
            oos.writeObject(eventos);
            oos.writeObject(compras);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        File f = new File("datos.dat");
        if (f.exists()) {
            try (ObjectInputStream ois =
                         new ObjectInputStream(new FileInputStream(f))) {
                eventos = (List<Evento>) ois.readObject();
                compras = (List<Compra>) ois.readObject();
            } catch (Exception e) {}
        }
    }

    public List<Evento> obtenerEventos() { return eventos; }

    public List<Compra> obtenerCompras() {
        verificarExpiracion();
        return compras;
    }

    public Usuario obtenerUsuarioActual() { return usuarioActual; }

    public void establecerUsuarioActual(Usuario u) {
        usuarioActual = u;
    }
}
