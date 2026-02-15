package gui;

import dto.Usuario;
import logic.SistemaBoleteria;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {

    public LoginDialog(SistemaBoleteria sistema) {

        setTitle("Inicio de Sesión");
        setSize(460, 380);
        setModal(true);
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
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Sistema de Boletería", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(primario);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);
        gbc.gridwidth = 1;

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblCedula = new JLabel("Cédula:");
        JLabel lblCorreo = new JLabel("Correo:");

        JLabel[] labels = { lblNombre, lblCedula, lblCorreo };
        for (JLabel l : labels) {
            l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            l.setForeground(texto);
        }

        JTextField txtNombre = new JTextField();
        JTextField txtCedula = new JTextField();
        JTextField txtCorreo = new JTextField();

        int y = 1;

        gbc.gridy = y; gbc.gridx = 0; panel.add(lblNombre, gbc);
        gbc.gridx = 1; panel.add(txtNombre, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(lblCedula, gbc);
        gbc.gridx = 1; panel.add(txtCedula, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(lblCorreo, gbc);
        gbc.gridx = 1; panel.add(txtCorreo, gbc);

        JButton btnEntrar = new JButton("Ingresar");
        btnEntrar.setBackground(primario);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = ++y;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btnEntrar, gbc);

        contenedor.add(panel);
        add(contenedor, BorderLayout.CENTER);

        btnEntrar.addActionListener(e -> {
            if (!txtNombre.getText().isEmpty() &&
                    !txtCedula.getText().isEmpty()) {

                sistema.establecerUsuarioActual(
                        new Usuario(
                                txtNombre.getText(),
                                txtCedula.getText(),
                                txtCorreo.getText())
                );
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Complete los campos obligatorios");
            }
        });
    }
}
