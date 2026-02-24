package modelo;

import modelo.excepciones.*;
import java.util.*;

public class Grafo {

    private final Map<String, Ciudad> ciudades = new HashMap<>();

    public int tamaño() {
        return ciudades.size();
    }

    public void agregarCiudad(String nombre) {

        if (ciudades.containsKey(nombre))
            throw new EntidadDuplicadaException("Ciudad ya existe.");

        ciudades.put(nombre, new Ciudad(nombre));
    }

    public void agregarRuta(String origen, String destino, int distancia) {

        Ciudad o = obtenerCiudad(origen);
        Ciudad d = obtenerCiudad(destino);

        o.agregarRuta(d, distancia);
        d.agregarRuta(o, distancia);//HACE QUE EL CÓDIGO SEA NO DIRIGIDO
    }

    private Ciudad obtenerCiudad(String nombre) {

        Ciudad c = ciudades.get(nombre);

        if (c == null)
            throw new EntidadNoEncontradaException("Ciudad no encontrada: " + nombre);

        return c;
    }

    public ResultadoRuta dijkstra(String origen, String destino) {

        obtenerCiudad(origen);
        obtenerCiudad(destino);

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>();
        Set<String> visitados = new HashSet<>();

        for (String ciudad : ciudades.keySet())
            distancias.put(ciudad, Integer.MAX_VALUE);

        distancias.put(origen, 0);

        PriorityQueue<String> cola =
                new PriorityQueue<>(Comparator.comparingInt(distancias::get));

        cola.add(origen);

        while (!cola.isEmpty()) {

            String actual = cola.poll();

            if (visitados.contains(actual)) continue;
            visitados.add(actual);

            for (Ruta r : ciudades.get(actual).getRutas()) {

                String vecino = r.getDestino().getNombre();
                int nuevaDist = distancias.get(actual) + r.getDistancia();

                if (nuevaDist < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDist);
                    anteriores.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        if (distancias.get(destino) == Integer.MAX_VALUE)
            throw new EntidadNoEncontradaException("No existe ruta disponible.");

        List<String> camino = new ArrayList<>();
        String paso = destino;

        while (paso != null) {
            camino.add(0, paso);
            paso = anteriores.get(paso);
        }

        return new ResultadoRuta(camino, distancias.get(destino));
    }

    
    public List<String> obtenerCiudades() {
        return new ArrayList<>(ciudades.keySet());
    }
}
