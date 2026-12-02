package graph;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Grafo no dirigido y ponderado implementado con lista de adyacencia:
 * cada vértice tiene asociada la lista de aristas que salen de él.
 */
public class Graph<T> {

    private final Map<T, List<Edge<T>>> adyacencias = new LinkedHashMap<>();

    public boolean agregarVertice(T vertice) {
        if (adyacencias.containsKey(vertice)) {
            return false;
        }
        adyacencias.put(vertice, new ArrayList<>());
        return true;
    }

    /**
     * Elimina el vértice y además borra, en cada vecino, la arista que
     * apuntaba hacia él; así no quedan conexiones colgando.
     */
    public boolean eliminarVertice(T vertice) {
        List<Edge<T>> aristas = adyacencias.remove(vertice);
        if (aristas == null) {
            return false;
        }
        for (Edge<T> arista : aristas) {
            adyacencias.get(arista.getDestination())
                       .removeIf(e -> e.getDestination().equals(vertice));
        }
        return true;
    }

    public boolean contieneVertice(T vertice) {
        return adyacencias.containsKey(vertice);
    }

    public Set<T> vertices() {
        return adyacencias.keySet();
    }
}
