package gui;

import dto.Compra;
import logic.SistemaBoleteria;

import javax.swing.*;
import java.awt.*;

public class ReportarPagoDialog extends JDialog {

    public ReportarPagoDialog(Frame padre, SistemaBoleteria sistema) {

        super(padre, "Reportar Pago", true);
        setSize(520, 340); // ⬅ más ancho
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(fondo);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Reporte de Pago", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(primario);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblCedula = new JLabel("Cédula del comprador:");
        JLabel lblComp = new JLabel("Número de comprobante:");
        JLabel lblValor = new JLabel("Valor pagado:");

        JLabel[] labels = { lblCedula, lblComp, lblValor };
        for (JLabel l : labels) {
            l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            l.setForeground(texto);
        }

        JTextField tCed = new JTextField(25);
        JTextField tComp = new JTextField(25);
        JTextField tValor = new JTextField(25);

        int y = 1;

        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.gridy = y; gbc.gridx = 0;
        panel.add(lblCedula, gbc);

        gbc.weightx = 0.7;
        gbc.gridx = 1;
        panel.add(tCed, gbc);

        gbc.gridy = ++y;
        gbc.weightx = 0.3;
        gbc.gridx = 0;
        panel.add(lblComp, gbc);

        gbc.weightx = 0.7;
        gbc.gridx = 1;
        panel.add(tComp, gbc);

        gbc.gridy = ++y;
        gbc.weightx = 0.3;
        gbc.gridx = 0;
        panel.add(lblValor, gbc);

        gbc.weightx = 0.7;
        gbc.gridx = 1;
        panel.add(tValor, gbc);

        JButton btn = new JButton("Validar y Registrar Pago");
        btn.setBackground(primario);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = ++y;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        panel.add(btn, gbc);

        add(panel, BorderLayout.CENTER);

        btn.addActionListener(e -> {
            Compra c = sistema.buscarReservaPorCedula(tCed.getText());

            if (c == null) {
                JOptionPane.showMessageDialog(this,
                        "Reserva no encontrada o expirada");
                return;
            }

            double valorPagado;
            try {
                valorPagado = Double.parseDouble(tValor.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Valor inválido");
                return;
            }

            if (valorPagado != c.obtenerValorTotal()) {
                JOptionPane.showMessageDialog(this,
                        "El valor no coincide con la reserva");
                return;
            }

            c.establecerNumeroComprobante(tComp.getText());
            c.establecerValorPagado(valorPagado);
            c.establecerEstado("Pagada");
            sistema.guardarDatos();

            JOptionPane.showMessageDialog(this,
                    "Pago registrado correctamente");
            dispose();
        });
    }
}
