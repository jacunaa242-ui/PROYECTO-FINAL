package vista;

import controlador.Controlador;
import modelo.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelInventario extends JPanel {

    private final DefaultTableModel modeloTabla;
    private final JTable tabla;

    private final JTextField txtSku;
    private final JTextField txtNombre;
    private final JTextField txtCantidad;
    private final JTextField txtCategoria;

    private final Controlador controlador;

    public PanelInventario(Controlador controlador) {

        this.controlador = controlador;

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setBackground(Estilos.PANEL);

        // =========================
        // TABLA
        // =========================
        modeloTabla = new DefaultTableModel(
                new String[]{"SKU", "Nombre", "Cantidad", "Categoría"}, 0
        );
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(26);
        tabla.setFont(Estilos.FUENTE_NORMAL);
        tabla.getTableHeader().setFont(Estilos.FUENTE_NORMAL);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // =========================
        // FORMULARIO
        // =========================
        JPanel formulario = new JPanel(new GridLayout(2, 4, 10, 5));
        formulario.setBackground(Estilos.PANEL);

        formulario.add(new JLabel("SKU"));
        formulario.add(new JLabel("Nombre"));
        formulario.add(new JLabel("Cantidad"));
        formulario.add(new JLabel("Categoría"));

        txtSku = new JTextField();
        txtNombre = new JTextField();
        txtCantidad = new JTextField();
        txtCategoria = new JTextField();

        Estilos.estilizarCampo(txtSku);
        Estilos.estilizarCampo(txtNombre);
        Estilos.estilizarCampo(txtCantidad);
        Estilos.estilizarCampo(txtCategoria);

        formulario.add(txtSku);
        formulario.add(txtNombre);
        formulario.add(txtCantidad);
        formulario.add(txtCategoria);

        // =========================
        // BOTONES
        // =========================
        JButton btnAgregar = new JButton("Agregar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");

        Estilos.estilizarBoton(btnAgregar);
        Estilos.estilizarBoton(btnBuscar);
        Estilos.estilizarBoton(btnModificar);
        Estilos.estilizarBoton(btnEliminar);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        botones.setBackground(Estilos.PANEL);

        botones.add(btnAgregar);
        botones.add(btnBuscar);
        botones.add(btnModificar);
        botones.add(btnEliminar);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(Estilos.PANEL);
        panelSuperior.add(formulario, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        // =========================
        // EVENTOS
        // =========================
        btnAgregar.addActionListener(e -> agregarProducto());
        btnBuscar.addActionListener(e -> buscarProducto());
        btnModificar.addActionListener(e -> modificarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());

        actualizarTabla();
    }

    // =========================
    // MÉTODOS
    // =========================

    private void agregarProducto() {
        try {
            Producto p = new Producto(
                    Integer.parseInt(txtSku.getText()),
                    txtNombre.getText(),
                    Integer.parseInt(txtCantidad.getText()),
                    txtCategoria.getText()
            );

            controlador.agregarProducto(p);
            actualizarTabla();
            limpiarCampos();

            JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void buscarProducto() {
        try {
            int sku = Integer.parseInt(txtSku.getText());
            Producto p = controlador.buscarProducto(sku);

            txtNombre.setText(p.getNombre());
            txtCantidad.setText(String.valueOf(p.getCantidad()));
            txtCategoria.setText(p.getCategoria());

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void modificarProducto() {
        try {
            int sku = Integer.parseInt(txtSku.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            String categoria = txtCategoria.getText();

            controlador.modificarProducto(sku, cantidad, categoria);
            actualizarTabla();

            JOptionPane.showMessageDialog(this, "Producto modificado correctamente.");

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void eliminarProducto() {
        try {
            int sku = Integer.parseInt(txtSku.getText());
            controlador.eliminarProducto(sku);

            actualizarTabla();
            limpiarCampos();

            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Producto p : controlador.listarProductos()) {
            modeloTabla.addRow(new Object[]{
                    p.getSku(),
                    p.getNombre(),
                    p.getCantidad(),
                    p.getCategoria()
            });
        }
    }

    private void limpiarCampos() {
        txtSku.setText("");
        txtNombre.setText("");
        txtCantidad.setText("");
        txtCategoria.setText("");
    }

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
