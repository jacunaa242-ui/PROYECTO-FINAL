package controlador;

import java.util.List;
import modelo.BST;
import modelo.Grafo;
import modelo.ListaDoble;
import modelo.Producto;
import modelo.ResultadoRuta;

public class Controlador {

    private final Grafo grafo = new Grafo();
    private final BST bst = new BST();
    private final ListaDoble historial = new ListaDoble();

    // ========================
    // PRODUCTOS
    // ========================

    public List<Producto> listarProductos() {
        return bst.obtenerListaProductos();
    }

    public void agregarProducto(Producto p) {
        try {
            bst.insertar(p);
            registrarEvento("PRODUCTO AGREGADO:\n" + p);
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }

    public Producto buscarProducto(int sku) {
        try {
            Producto p = bst.buscar(sku);
            registrarEvento("PRODUCTO CONSULTADO:\n" + p);
            return p;
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }

    public void eliminarProducto(int sku) {
        try {
            Producto p = bst.buscar(sku);
            bst.eliminar(sku);
            registrarEvento("PRODUCTO ELIMINADO:\n" + p);
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }

    // ========================
    // HISTORIAL
    // ========================

    private void registrarEvento(String mensaje) {
        historial.agregar(mensaje);
    }

    private void registrarError(String mensaje) {
        historial.agregar("ERROR: " + mensaje);
    }

    public ListaDoble getHistorial() {
        return historial;
    }

    // ========================
    // CIUDADES Y RUTAS
    // ========================

    public void agregarCiudad(String nombre) {
        try {
            grafo.agregarCiudad(nombre);
            registrarEvento("CIUDAD AGREGADA: " + nombre);
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }

    public void agregarRuta(String origen, String destino, int distancia) {
        try {
            grafo.agregarRuta(origen, destino, distancia);
            registrarEvento(
                "RUTA AGREGADA: " +
                origen + " → " + destino +
                " | Distancia: " + distancia + " km"
            );
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }

    public ResultadoRuta calcularRuta(String o, String d) {
        try {
            ResultadoRuta r = grafo.dijkstra(o, d);
            registrarEvento("RUTA CALCULADA:\n" + r);
            return r;
        } catch (RuntimeException e) {
            registrarError(e.getMessage());
            throw e;
        }
    }


    
    public void modificarProducto(int sku, int nuevaCantidad, String nuevaCategoria) {
    try {
        Producto p = bst.buscar(sku);
        p.actualizarCantidad(nuevaCantidad);

        registrarEvento(
                "PRODUCTO MODIFICADO:\n" +
                "SKU: " + p.getSku() +
                "\nNombre: " + p.getNombre() +
                "\nCantidad: " + nuevaCantidad +
                "\nCategoría: " + nuevaCategoria
        );

    } catch (RuntimeException e) {
        registrarError(e.getMessage());
        throw e;
    }
}
    
    // ========================
    // LISTADO DE CIUDADES (NUEVO)
    // ========================

    public java.util.List<String> listarCiudades() {
        return grafo.obtenerCiudades();
    }
}
