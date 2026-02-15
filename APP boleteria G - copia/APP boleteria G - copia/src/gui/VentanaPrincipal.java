package gui;

import logic.SistemaBoleteria;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private SistemaBoleteria sistema;

    public VentanaPrincipal(SistemaBoleteria sistema) {

        this.sistema = sistema;

        setTitle("Sistema de Boletería");
        setSize(520, 460);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(fondo);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primario, 1),
                BorderFactory.createEmptyBorder(25, 40, 25, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Sistema de Boletería", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(primario);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        panel.add(titulo, gbc);

        JLabel usuario = new JLabel(
                "Bienvenido, " + sistema.obtenerUsuarioActual().obtenerNombre(),
                SwingConstants.CENTER);
        usuario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        usuario.setForeground(texto);

        gbc.gridy++;
        panel.add(usuario, gbc);

        JButton btnCrear = crearBoton("Crear Evento", primario);
        JButton btnEventos = crearBoton("Eventos Disponibles", primario);
        JButton btnPago = crearBoton("Reportar Pago", primario);
        JButton btnCompras = crearBoton("Mis Compras", primario);
        JButton btnSalir = crearBoton("Salir", new Color(192, 57, 43));

        gbc.gridy++;
        panel.add(btnCrear, gbc);

        gbc.gridy++;
        panel.add(btnEventos, gbc);

        gbc.gridy++;
        panel.add(btnPago, gbc);

        gbc.gridy++;
        panel.add(btnCompras, gbc);

        gbc.gridy++;
        panel.add(btnSalir, gbc);

        contenedor.add(panel);
        add(contenedor, BorderLayout.CENTER);

        btnCrear.addActionListener(e ->
                new CrearEventoDialog(this, sistema).setVisible(true));

        btnEventos.addActionListener(e ->
                new EventosDisponiblesDialog(this, sistema).setVisible(true));

        btnPago.addActionListener(e ->
                new ReportarPagoDialog(this, sistema).setVisible(true));

        btnCompras.addActionListener(e ->
                new MisComprasDialog(this, sistema).setVisible(true));

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
