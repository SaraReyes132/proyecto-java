package gui;

import dto.Compra;
import logic.SistemaBoleteria;

import javax.swing.*;
import java.awt.*;

public class CompraDialog extends JDialog {

    public CompraDialog(Frame padre, SistemaBoleteria sistema,
                        String nomEvento, String fechaE) {

        super(padre, "Comprar Boletas", true);
        setSize(420, 360);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(fondo);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Reserva de Boletas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(primario);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        JLabel lblEvento = new JLabel("Evento:");
        JLabel lblEventoNombre = new JLabel(nomEvento);
        lblEventoNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel lblZona = new JLabel("Zona:");
        JComboBox<String> z = new JComboBox<>(new String[]{
                "Zona A", "Zona B", "Zona C"
        });

        JLabel lblCantidad = new JLabel("Cantidad (máx. 10):");
        JTextField cant = new JTextField();

        JLabel lblPago = new JLabel("Método de pago:");
        JComboBox<String> pago = new JComboBox<>(new String[]{
                "Tarjeta de Crédito", "Débito", "PSE"
        });

        JLabel[] labels = { lblEvento, lblZona, lblCantidad, lblPago };
        for (JLabel l : labels) {
            l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            l.setForeground(texto);
        }

        gbc.gridy++;
        gbc.gridx = 0; panel.add(lblEvento, gbc);
        gbc.gridx = 1; panel.add(lblEventoNombre, gbc);

        gbc.gridy++;
        gbc.gridx = 0; panel.add(lblZona, gbc);
        gbc.gridx = 1; panel.add(z, gbc);

        gbc.gridy++;
        gbc.gridx = 0; panel.add(lblCantidad, gbc);
        gbc.gridx = 1; panel.add(cant, gbc);

        gbc.gridy++;
        gbc.gridx = 0; panel.add(lblPago, gbc);
        gbc.gridx = 1; panel.add(pago, gbc);

        JButton btn = new JButton("Reservar Boletas");
        btn.setBackground(primario);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btn, gbc);

        add(panel, BorderLayout.CENTER);

        btn.addActionListener(e -> {
            int n;
            try {
                n = Integer.parseInt(cant.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida");
                return;
            }

            if (n <= 0) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida");
                return;
            }

            int totalActual = sistema.obtenerCompras().stream()
                    .filter(c -> c.obtenerCedulaComprador()
                            .equals(sistema.obtenerUsuarioActual().obtenerCedula()))
                    .filter(c -> !c.obtenerEstado().equals("Cancelada"))
                    .mapToInt(Compra::obtenerNumeroBoletas)
                    .sum();

            if (totalActual + n > 10) {
                JOptionPane.showMessageDialog(this,
                        "No puede comprar más de 10 boletas en total");
                return;
            }

            Compra c = new Compra();
            c.establecerNombreEvento(nomEvento);
            c.establecerFechaEvento(fechaE);
            c.establecerZona(z.getSelectedItem().toString());
            c.establecerNumeroBoletas(n);
            c.establecerMetodoPago(pago.getSelectedItem().toString());
            c.establecerCedulaComprador(
                    sistema.obtenerUsuarioActual().obtenerCedula());
            c.establecerNombreComprador(
                    sistema.obtenerUsuarioActual().obtenerNombre());
            c.establecerValorTotal(n * 50000);

            sistema.registrarCompra(c);
            JOptionPane.showMessageDialog(this,
                    "Reserva realizada por 24 horas");
            dispose();
        });
    }
}
