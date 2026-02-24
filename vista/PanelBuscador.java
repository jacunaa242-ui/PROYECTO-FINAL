package vista;

import controlador.Controlador;
import modelo.ResultadoRuta;
import javax.swing.*;
import java.awt.*;

public class PanelBuscador extends JPanel {

    private final JComboBox<String> origen;
    private final JComboBox<String> destino;
    private final Controlador controlador;

    public PanelBuscador(Controlador controlador) {
        this.controlador = controlador;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        origen = new JComboBox<>();
        destino = new JComboBox<>();

        JButton btnActualizar = new JButton("Actualizar Ciudades");
        btnActualizar.addActionListener(e -> cargarCiudades());

        JTextArea resultado = new JTextArea();
        resultado.setEditable(false);

        JButton btnCalcular = new JButton("Calcular Ruta");

        JPanel top = new JPanel();
        top.add(new JLabel("Origen:"));
        top.add(origen);
        top.add(new JLabel("Destino:"));
        top.add(destino);
        top.add(btnCalcular);
        top.add(btnActualizar);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(resultado), BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> {
            try {
                ResultadoRuta r = controlador.calcularRuta(
                        origen.getSelectedItem().toString(),
                        destino.getSelectedItem().toString()
                );
                resultado.setText(r.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        cargarCiudades();
    }

    private void cargarCiudades() {
        origen.removeAllItems();
        destino.removeAllItems();

        for (String ciudad : controlador.listarCiudades()) {
            origen.addItem(ciudad);
            destino.addItem(ciudad);
        }
    }
}