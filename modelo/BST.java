package modelo;

import modelo.excepciones.*;
import java.util.*;

public class BST {

    private NodoBST raiz;
    private int tamaño;

    public int tamaño() { return tamaño; }

    public void insertar(Producto producto) {
        raiz = insertarRec(raiz, producto);
        tamaño++;
    }

    private NodoBST insertarRec(NodoBST nodo, Producto p) {

        if (nodo == null)
            return new NodoBST(p);

        if (p.getSku() < nodo.getProducto().getSku())
            nodo.setIzquierdo(insertarRec(nodo.getIzquierdo(), p));

        else if (p.getSku() > nodo.getProducto().getSku())
            nodo.setDerecho(insertarRec(nodo.getDerecho(), p));

        else
            throw new EntidadDuplicadaException("Producto duplicado.");

        return nodo;
    }

    public Producto buscar(int sku) {
        NodoBST nodo = buscarRec(raiz, sku);
        if (nodo == null)
            throw new EntidadNoEncontradaException("Producto no encontrado.");
        return nodo.getProducto();
    }

    private NodoBST buscarRec(NodoBST nodo, int sku) {

        if (nodo == null) return null;

        if (sku == nodo.getProducto().getSku())
            return nodo;

        return sku < nodo.getProducto().getSku()
                ? buscarRec(nodo.getIzquierdo(), sku)
                : buscarRec(nodo.getDerecho(), sku);
    }

    public void eliminar(int sku) {

        if (buscarRec(raiz, sku) == null)
            throw new EntidadNoEncontradaException("Producto no encontrado.");

        raiz = eliminarRec(raiz, sku);
        tamaño--;
    }

    private NodoBST eliminarRec(NodoBST nodo, int sku) {

        if (sku < nodo.getProducto().getSku())
            nodo.setIzquierdo(eliminarRec(nodo.getIzquierdo(), sku));

        else if (sku > nodo.getProducto().getSku())
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), sku));

        else {

            if (nodo.getIzquierdo() == null && nodo.getDerecho() == null)
                return null;

            if (nodo.getIzquierdo() == null)
                return nodo.getDerecho();

            if (nodo.getDerecho() == null)
                return nodo.getIzquierdo();

            NodoBST sucesor = encontrarMin(nodo.getDerecho());
            nodo.setProducto(sucesor.getProducto());
            nodo.setDerecho(eliminarRec(nodo.getDerecho(),
                    sucesor.getProducto().getSku()));
        }

        return nodo;
    }

    private NodoBST encontrarMin(NodoBST nodo) {
        while (nodo.getIzquierdo() != null)
            nodo = nodo.getIzquierdo();
        return nodo;
    }

    public List<Producto> obtenerListaProductos() {
        List<Producto> lista = new ArrayList<>();
        inOrder(raiz, lista);
        return lista;
    }

    private void inOrder(NodoBST nodo, List<Producto> lista) {
        if (nodo != null) {
            inOrder(nodo.getIzquierdo(), lista);
            lista.add(nodo.getProducto());
            inOrder(nodo.getDerecho(), lista);
        }
    }
}