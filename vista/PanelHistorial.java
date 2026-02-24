package vista;

import controlador.Controlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelHistorial extends JPanel {

    private final DefaultTableModel modelo;
    private final JTable tabla;

    public PanelHistorial(Controlador controlador) {

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(Estilos.PANEL);

        // =========================
        // TABLA DE HISTORIAL
        // =========================
        modelo = new DefaultTableModel(
                new String[]{"Tipo", "Detalle"}, 0
        );

        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.getTableHeader().setFont(Estilos.FUENTE_NORMAL);
        tabla.setEnabled(false);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // =========================
        // BOTONES
        // =========================
        JButton btnAnterior = new JButton("◀ Anterior");
        JButton btnSiguiente = new JButton("Siguiente ▶");

        Estilos.estilizarBoton(btnAnterior);
        Estilos.estilizarBoton(btnSiguiente);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setBackground(Estilos.PANEL);
        panelBotones.add(btnAnterior);
        panelBotones.add(btnSiguiente);

        add(panelBotones, BorderLayout.SOUTH);

        // =========================
        // EVENTOS
        // =========================
        btnAnterior.addActionListener(e ->
                mostrarEvento(controlador.getHistorial().anterior())
        );

        btnSiguiente.addActionListener(e ->
                mostrarEvento(controlador.getHistorial().siguiente())
        );

        // Mostrar evento inicial
        mostrarEvento(controlador.getHistorial().obtenerActual());
    }

    // =========================
    // FORMATEO PROFESIONAL
    // =========================
    private void mostrarEvento(String evento) {

        modelo.setRowCount(0);

        String tipo = "SISTEMA";
        String detalle = evento;

        if (evento.startsWith("PRODUCTO")) {
            tipo = "PRODUCTO";
        } else if (evento.startsWith("CIUDAD")) {
            tipo = "RED";
        } else if (evento.startsWith("RUTA")) {
            tipo = "RUTA";
        } else if (evento.startsWith("ERROR")) {
            tipo = "ERROR";
        }

        modelo.addRow(new Object[]{ tipo, detalle });
    }
}
