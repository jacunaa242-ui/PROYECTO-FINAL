package vista;

import controlador.Controlador;
import javax.swing.*;
import java.awt.*;

public class PanelRed extends JPanel {

    private final Controlador controlador;
    private final JTextField txtCiudad;
    private final JTextField txtOrigen;
    private final JTextField txtDestino;
    private final JTextField txtDistancia;

    public PanelRed(Controlador controlador) {
        this.controlador = controlador;

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ========================
        // PANEL CIUDADES
        // ========================
        JPanel panelCiudad = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelCiudad.setBorder(BorderFactory.createTitledBorder("Registrar Ciudad"));

        txtCiudad = new JTextField(15);
        JButton btnAgregarCiudad = new JButton("Agregar");

        btnAgregarCiudad.addActionListener(e -> agregarCiudad());

        panelCiudad.add(new JLabel("Nombre:"));
        panelCiudad.add(txtCiudad);
        panelCiudad.add(btnAgregarCiudad);

        // ========================
        // PANEL RUTAS
        // ========================
        JPanel panelRuta = new JPanel(new GridLayout(4, 2, 10, 10));
        panelRuta.setBorder(BorderFactory.createTitledBorder("Registrar Ruta"));

        txtOrigen = new JTextField();
        txtDestino = new JTextField();
        txtDistancia = new JTextField();

        JButton btnAgregarRuta = new JButton("Agregar Ruta");
        btnAgregarRuta.addActionListener(e -> agregarRuta());

        panelRuta.add(new JLabel("Origen:"));
        panelRuta.add(txtOrigen);
        panelRuta.add(new JLabel("Destino:"));
        panelRuta.add(txtDestino);
        panelRuta.add(new JLabel("Distancia (km):"));
        panelRuta.add(txtDistancia);
        panelRuta.add(new JLabel());
        panelRuta.add(btnAgregarRuta);

        add(panelCiudad, BorderLayout.NORTH);
        add(panelRuta, BorderLayout.CENTER);
    }

    // ========================
    // VALIDACIONES
    // ========================

    private void agregarCiudad() {
        String nombre = txtCiudad.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("El nombre de la ciudad no puede estar vacío.");
            return;
        }

        try {
            controlador.agregarCiudad(nombre);
            JOptionPane.showMessageDialog(this, "Ciudad agregada correctamente.");
            txtCiudad.setText("");
        } catch (Exception ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void agregarRuta() {
        String origen = txtOrigen.getText().trim();
        String destino = txtDestino.getText().trim();
        String distTexto = txtDistancia.getText().trim();

        if (origen.isEmpty() || destino.isEmpty() || distTexto.isEmpty()) {
            mostrarError("Complete todos los campos de la ruta.");
            return;
        }

        try {
            int distancia = Integer.parseInt(distTexto);
            if (distancia <= 0) {
                mostrarError("La distancia debe ser mayor que cero.");
                return;
            }

            controlador.agregarRuta(origen, destino, distancia);
            JOptionPane.showMessageDialog(this, "Ruta registrada correctamente.");

            txtOrigen.setText("");
            txtDestino.setText("");
            txtDistancia.setText("");

        } catch (NumberFormatException e) {
            mostrarError("La distancia debe ser un número válido.");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}