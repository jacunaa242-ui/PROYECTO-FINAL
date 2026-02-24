package modelo;

import java.util.*;

public class Ciudad {

    private final String nombre;
    private final List<Ruta> rutas;

    public Ciudad(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre inválido.");

        this.nombre = nombre;
        this.rutas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public List<Ruta> getRutas() { return Collections.unmodifiableList(rutas); }

    public void agregarRuta(Ciudad destino, int distancia) {

        for (Ruta r : rutas) {
            if (r.getDestino().equals(destino))
                throw new IllegalArgumentException("Ruta duplicada.");
        }

        rutas.add(new Ruta(destino, distancia));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ciudad)) return false;
        Ciudad ciudad = (Ciudad) o;
        return nombre.equals(ciudad.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}
