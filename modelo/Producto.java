package modelo;

import modelo.excepciones.ValidacionException;

public class Producto {

    private final int sku;
    private final String nombre;
    private int cantidad;
    private final String categoria;

    public Producto(int sku, String nombre, int cantidad, String categoria) {

        if (sku <= 0)
            throw new ValidacionException("SKU inválido.");

        if (nombre == null || nombre.isBlank())
            throw new ValidacionException("Nombre inválido.");

        if (cantidad < 0)
            throw new ValidacionException("Cantidad inválida.");

        if (categoria == null || categoria.isBlank())
            throw new ValidacionException("Categoría inválida.");

        this.sku = sku;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public int getSku() { return sku; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public String getCategoria() { return categoria; }

    public void actualizarCantidad(int nuevaCantidad) {
        if (nuevaCantidad < 0)
            throw new ValidacionException("Cantidad inválida.");
        this.cantidad = nuevaCantidad;
    }

    @Override
    public String toString() {
        return "SKU: " + sku + " | " + nombre +
               " | Stock: " + cantidad +
               " | Cat: " + categoria;
    }
}