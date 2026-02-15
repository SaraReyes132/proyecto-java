package gui;

import dto.Evento;
import logic.SistemaBoleteria;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CrearEventoDialog extends JDialog {

    public CrearEventoDialog(Frame padre, SistemaBoleteria sistema) {

        super(padre, "Crear Evento", true);
        setSize(480, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(fondo);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Crear Nuevo Evento", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(primario);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);
        gbc.gridwidth = 1;

        JTextField tNom = new JTextField();
        JTextField tLug = new JTextField();
        JTextField tPat = new JTextField();

        JSpinner fecha = new JSpinner(new SpinnerDateModel());
        fecha.setEditor(new JSpinner.DateEditor(fecha, "yyyy-MM-dd"));

        JSpinner hora = new JSpinner(new SpinnerDateModel());
        hora.setEditor(new JSpinner.DateEditor(hora, "HH:mm"));

        JTextField tA = new JTextField("200");
        JTextField tB = new JTextField("100");
        JTextField tC = new JTextField("50");

        JLabel[] labels = {
                new JLabel("Nombre del evento:"),
                new JLabel("Fecha del evento:"),
                new JLabel("Hora del evento:"),
                new JLabel("Lugar:"),
                new JLabel("Patrocinador:"),
                new JLabel("Boletas Zona A:"),
                new JLabel("Boletas Zona B:"),
                new JLabel("Boletas Zona C:")
        };

        for (JLabel l : labels) {
            l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            l.setForeground(texto);
        }

        int y = 1;

        gbc.gridy = y; gbc.gridx = 0; panel.add(labels[0], gbc);
        gbc.gridx = 1; panel.add(tNom, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[1], gbc);
        gbc.gridx = 1; panel.add(fecha, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[2], gbc);
        gbc.gridx = 1; panel.add(hora, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[3], gbc);
        gbc.gridx = 1; panel.add(tLug, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[4], gbc);
        gbc.gridx = 1; panel.add(tPat, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[5], gbc);
        gbc.gridx = 1; panel.add(tA, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[6], gbc);
        gbc.gridx = 1; panel.add(tB, gbc);

        gbc.gridy = ++y; gbc.gridx = 0; panel.add(labels[7], gbc);
        gbc.gridx = 1; panel.add(tC, gbc);

        JButton btn = new JButton("Guardar Evento");
        btn.setBackground(primario);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = ++y;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btn, gbc);

        add(panel, BorderLayout.CENTER);

        btn.addActionListener(e -> {
            SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat h = new SimpleDateFormat("HH:mm");

            Evento ev = new Evento();
            ev.establecerNombre(tNom.getText());
            ev.establecerFecha(f.format((Date) fecha.getValue()));
            ev.establecerHora(h.format((Date) hora.getValue()));
            ev.establecerLugar(tLug.getText());
            ev.establecerPatrocinador(tPat.getText());
            ev.establecerBoletasZonaA(Integer.parseInt(tA.getText()));
            ev.establecerBoletasZonaB(Integer.parseInt(tB.getText()));
            ev.establecerBoletasZonaC(Integer.parseInt(tC.getText()));

            sistema.registrarEvento(ev);
            JOptionPane.showMessageDialog(this, "Evento creado correctamente");
            dispose();
        });
    }
}
