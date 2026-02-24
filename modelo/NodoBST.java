package modelo;

class NodoBST {

    private Producto producto;
    private NodoBST izquierdo;
    private NodoBST derecho;

    public NodoBST(Producto producto) {
        this.producto = producto;
    }

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public NodoBST getIzquierdo() {
		return izquierdo;
	}

	public void setIzquierdo(NodoBST izquierdo) {
		this.izquierdo = izquierdo;
	}

	public NodoBST getDerecho() {
		return derecho;
	}

	public void setDerecho(NodoBST derecho) {
		this.derecho = derecho;
	}
    
    
}
