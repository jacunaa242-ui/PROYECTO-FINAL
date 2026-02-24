package modelo;

class NodoHistorial {

    private String descripcion;
    private NodoHistorial anterior, siguiente;

    public NodoHistorial(String descripcion) {
        this.setDescripcion(descripcion);
    }

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public NodoHistorial getAnterior() {
		return anterior;
	}

	public void setAnterior(NodoHistorial anterior) {
		this.anterior = anterior;
	}

	public NodoHistorial getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(NodoHistorial siguiente) {
		this.siguiente = siguiente;
	}
}
