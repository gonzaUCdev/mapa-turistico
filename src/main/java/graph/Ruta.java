package graph;

import java.util.List;

/**
 * Resultado de una búsqueda de camino: la secuencia de vértices
 * y la distancia total recorrida. Si no hay camino, la lista está vacía.
 */
public record Ruta<T>(List<T> camino, double distanciaTotal) {

    public boolean existe() {
        return !camino.isEmpty();
    }

    public int paradas() {
        return Math.max(0, camino.size() - 1);
    }
}
