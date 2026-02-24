package vista;

import controlador.Controlador;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema de Gestión de Red de Suministros");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //fondo moderno
        getContentPane().setBackground(Estilos.FONDO);

        Controlador controlador = new Controlador();

        JTabbedPane tabs = new JTabbedPane();
        //fuente uniforme y profesional
        tabs.setFont(Estilos.FUENTE_NORMAL);

        tabs.addTab("Red", new PanelRed(controlador));
        tabs.addTab("Buscador", new PanelBuscador(controlador));
        tabs.addTab("Inventario", new PanelInventario(controlador));
        tabs.addTab("Historial", new PanelHistorial(controlador));

        add(tabs, BorderLayout.CENTER);
    }
}
