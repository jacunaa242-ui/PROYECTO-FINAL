package modelo;

import java.util.List;

public class ResultadoRuta {

    private List<String> camino;
    private int distanciaTotal;

    public ResultadoRuta(List<String> camino, int distanciaTotal) {
        this.camino = camino;
        this.distanciaTotal = distanciaTotal;
    }

    public List<String> getCamino() {
        return camino;
    }

    public int getDistanciaTotal() {
        return distanciaTotal;
    }

    @Override
    public String toString() {
        return "Camino: " + camino + " | Distancia total: " + distanciaTotal + " km";
    }
}
