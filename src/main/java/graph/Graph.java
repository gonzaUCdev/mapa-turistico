package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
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

    /**
     * Crea la conexión en ambos sentidos porque el grafo es no dirigido.
     * Si la conexión ya existía, solo se actualiza su distancia.
     */
    public void agregarConexion(T origen, T destino, double peso) {
        validarVertice(origen);
        validarVertice(destino);
        if (origen.equals(destino)) {
            throw new IllegalArgumentException("Un vértice no se conecta consigo mismo");
        }
        guardarArista(origen, destino, peso);
        guardarArista(destino, origen, peso);
    }

    private void guardarArista(T desde, T hacia, double peso) {
        Edge<T> existente = buscarArista(desde, hacia);
        if (existente != null) {
            existente.setWeight(peso);
        } else {
            adyacencias.get(desde).add(new Edge<>(hacia, peso));
        }
    }

    /** Elimina la conexión en ambos sentidos. */
    public boolean eliminarConexion(T origen, T destino) {
        validarVertice(origen);
        validarVertice(destino);
        boolean ida = adyacencias.get(origen).removeIf(e -> e.getDestination().equals(destino));
        boolean vuelta = adyacencias.get(destino).removeIf(e -> e.getDestination().equals(origen));
        return ida && vuelta;
    }

    /** Vecinos directos de un vértice con el peso de cada conexión. */
    public List<Edge<T>> vecinos(T vertice) {
        validarVertice(vertice);
        return adyacencias.get(vertice);
    }

    public boolean existeConexionDirecta(T origen, T destino) {
        validarVertice(origen);
        validarVertice(destino);
        return buscarArista(origen, destino) != null;
    }

    /** En un grafo no dirigido el grado es la cantidad de conexiones del vértice. */
    public int grado(T vertice) {
        return vecinos(vertice).size();
    }

    public int cantidadConexiones() {
        int total = 0;
        for (List<Edge<T>> aristas : adyacencias.values()) {
            total += aristas.size();
        }
        return total / 2; // cada conexión está guardada dos veces
    }

    private Edge<T> buscarArista(T desde, T hacia) {
        for (Edge<T> arista : adyacencias.get(desde)) {
            if (arista.getDestination().equals(hacia)) {
                return arista;
            }
        }
        return null;
    }

    private void validarVertice(T vertice) {
        if (!adyacencias.containsKey(vertice)) {
            throw new IllegalArgumentException("No existe el vértice " + vertice);
        }
    }

    /**
     * BFS (búsqueda en anchura): usa una cola. Primero visita el inicio (nivel 0),
     * luego todos sus vecinos (nivel 1), luego los vecinos de esos vecinos (nivel 2)...
     * Devuelve los vértices agrupados por nivel de distancia en saltos.
     */
    public List<List<T>> bfs(T inicio) {
        validarVertice(inicio);
        List<List<T>> niveles = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        Queue<T> cola = new ArrayDeque<>();
        visitados.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int tamanoNivel = cola.size();
            List<T> nivelActual = new ArrayList<>();
            for (int i = 0; i < tamanoNivel; i++) {
                T actual = cola.poll();
                nivelActual.add(actual);
                for (Edge<T> arista : adyacencias.get(actual)) {
                    T vecino = arista.getDestination();
                    if (visitados.add(vecino)) {   // add devuelve false si ya estaba
                        cola.add(vecino);
                    }
                }
            }
            niveles.add(nivelActual);
        }
        return niveles;
    }

    /**
     * DFS (búsqueda en profundidad) recursiva: desde cada vértice avanza al
     * primer vecino no visitado y sigue bajando; solo cuando ya no puede
     * avanzar regresa (la pila de llamadas hace el retroceso).
     */
    public List<T> dfs(T inicio) {
        validarVertice(inicio);
        List<T> orden = new ArrayList<>();
        dfs(inicio, new HashSet<>(), orden);
        return orden;
    }

    private void dfs(T actual, Set<T> visitados, List<T> orden) {
        visitados.add(actual);
        orden.add(actual);
        for (Edge<T> arista : adyacencias.get(actual)) {
            T vecino = arista.getDestination();
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados, orden);
            }
        }
    }
}
