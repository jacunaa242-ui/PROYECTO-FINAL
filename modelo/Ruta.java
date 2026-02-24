package modelo;

public class Ruta {

    private final Ciudad destino;
    private final int distancia;

    public Ruta(Ciudad destino, int distancia) {
        if (distancia <= 0)
            throw new IllegalArgumentException("La distancia debe ser positiva.");

        this.destino = destino;
        this.distancia = distancia;
    }

    public Ciudad getDestino() { return destino; }
    public int getDistancia() { return distancia; }

    @Override
    public String toString() {
        return destino.getNombre() + " (" + distancia + " km)";
    }
}
