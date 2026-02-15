package dto;

import java.io.Serializable;

public class Compra implements Serializable, Comparable<Compra> {

    private static final long serialVersionUID = 1L;

    private String nombreEvento;
    private String zona;
    private int numeroBoletas;
    private String metodoPago;
    private String cedulaComprador;
    private String nombreComprador;
    private String estado;
    private long timestampReserva;
    private String numeroComprobante;
    private String fechaEvento;
    private double valorTotal;
    private String ubicaciones;
    private double valorPagado;

    public Compra() {
        this.estado = "Reservada";
        this.timestampReserva = System.currentTimeMillis();
    }

    public String obtenerNombreEvento() { return nombreEvento; }
    public void establecerNombreEvento(String n) { nombreEvento = n; }

    public String obtenerZona() { return zona; }
    public void establecerZona(String z) { zona = z; }

    public int obtenerNumeroBoletas() { return numeroBoletas; }
    public void establecerNumeroBoletas(int n) { numeroBoletas = n; }

    public String obtenerMetodoPago() { return metodoPago; }
    public void establecerMetodoPago(String m) { metodoPago = m; }

    public String obtenerCedulaComprador() { return cedulaComprador; }
    public void establecerCedulaComprador(String c) { cedulaComprador = c; }

    public String obtenerNombreComprador() { return nombreComprador; }
    public void establecerNombreComprador(String n) { nombreComprador = n; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String e) { estado = e; }

    public long obtenerTimestampReserva() { return timestampReserva; }

    public String obtenerNumeroComprobante() { return numeroComprobante; }
    public void establecerNumeroComprobante(String n) { numeroComprobante = n; }

    public String obtenerFechaEvento() { return fechaEvento; }
    public void establecerFechaEvento(String f) { fechaEvento = f; }

    public double obtenerValorTotal() { return valorTotal; }
    public void establecerValorTotal(double v) { valorTotal = v; }

    public String obtenerUbicaciones() { return ubicaciones; }
    public void establecerUbicaciones(String u) { ubicaciones = u; }

    public double obtenerValorPagado() { return valorPagado; }
    public void establecerValorPagado(double v) { valorPagado = v; }

    @Override
    public int compareTo(Compra otra) {
        return Long.compare(otra.timestampReserva, this.timestampReserva);
    }
}
