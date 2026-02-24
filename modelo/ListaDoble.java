package modelo;

public class ListaDoble {

    private NodoHistorial cabeza, cola, actual;
    private int tamaño;

    public int tamaño() { return tamaño; }

    public void agregar(String descripcion) {

        if (descripcion == null || descripcion.isBlank())
            throw new IllegalArgumentException("Descripción inválida.");

        NodoHistorial nuevo = new NodoHistorial(descripcion);

        if (cabeza == null) {
            cabeza = cola = actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
            actual = nuevo;
        }

        tamaño++;
    }

    public String siguiente() {
        if (actual != null && actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            return actual.getDescripcion();
        }
        return "No hay más registros.";
    }

    public String anterior() {
        if (actual != null && actual.getAnterior() != null) {
            actual = actual.getAnterior();
            return actual.getDescripcion();
        }
        return "No hay registros anteriores.";
    }

    public String obtenerActual() {
        return actual != null ? actual.getDescripcion() : "Historial vacío.";
    }
}
