package graph;

/**
 * Arista de la lista de adyacencia: guarda hacia dónde va la conexión
 * y su peso (en este proyecto, la distancia en kilómetros).
 */
public class Edge<T> {

    private final T destination;
    private double weight;

    public Edge(T destination, double weight) {
        this.destination = destination;
        this.weight = weight;
    }

    public T getDestination() { return destination; }

    public double getWeight() { return weight; }

    public void setWeight(double weight) { this.weight = weight; }
}
