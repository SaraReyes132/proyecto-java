package gui;

import dto.Compra;
import logic.SistemaBoleteria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class MisComprasDialog extends JDialog {

    public MisComprasDialog(Frame padre, SistemaBoleteria sistema) {

        super(padre, "Mis Compras", true);
        setSize(780, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color primario = new Color(46, 134, 193);
        Color texto = new Color(44, 62, 80);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(fondo);
        contenedor.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titulo = new JLabel("Mis Compras", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(primario);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        contenedor.add(titulo, BorderLayout.NORTH);

        String[] col = {
                "Evento",
                "Boletas",
                "Ubicaciones",
                "Valor",
                "Estado",
                "Fecha del Evento"
        };

        DefaultTableModel mod = new DefaultTableModel(col, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<Compra> lista = sistema.obtenerCompras();
        Collections.sort(lista);

        for (Compra c : lista) {
            mod.addRow(new Object[]{
                    c.obtenerNombreEvento(),
                    c.obtenerNumeroBoletas(),
                    c.obtenerUbicaciones(),
                    c.obtenerValorTotal(),
                    c.obtenerEstado(),
                    c.obtenerFechaEvento()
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
        add(contenedor);
    }
}
