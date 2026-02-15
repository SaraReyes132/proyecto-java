package gui;

import dto.Evento;
import logic.SistemaBoleteria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class EventosDisponiblesDialog extends JDialog {

    public EventosDisponiblesDialog(Frame padre, SistemaBoleteria sistema) {

        super(padre, "Eventos Disponibles", true);
        setSize(720, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(fondo);
        contenedor.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titulo = new JLabel("Eventos Disponibles", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(primario);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        contenedor.add(titulo, BorderLayout.NORTH);

        String[] col = {"Fecha", "Nombre del Evento", "Zona A", "Zona B", "Zona C"};
        DefaultTableModel mod = new DefaultTableModel(col, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Evento e : sistema.obtenerEventos()) {
            mod.addRow(new Object[]{
                    e.obtenerFecha(),
                    e.obtenerNombre(),
                    e.obtenerBoletasZonaA(),
                    e.obtenerBoletasZonaB(),
                    e.obtenerBoletasZonaC()
            });
        }

        JTable tabla = new JTable(mod);
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(primario);
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setGridColor(new Color(220, 220, 220));

        JTableHeader header = tabla.getTableHeader();
        header.setBackground(primario);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(primario, 1));

        contenedor.add(scroll, BorderLayout.CENTER);

        JButton btnReservar = new JButton("Ir a Reserva");
        btnReservar.setBackground(primario);
        btnReservar.setForeground(Color.WHITE);
        btnReservar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReservar.setFocusPainted(false);
        btnReservar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnReservar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(fondo);
        panelBoton.add(btnReservar);

        contenedor.add(panelBoton, BorderLayout.SOUTH);

        add(contenedor);

        btnReservar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                String nombreE = tabla.getValueAt(fila, 1).toString();
                String fechaE = tabla.getValueAt(fila, 0).toString();
                new CompraDialog(padre, sistema, nombreE, fechaE).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Seleccione un evento para continuar");
            }
        });
    }
}
