package service;

import graph.Edge;
import graph.Graph;
import graph.Ruta;
import model.ElementoTuristico;
import model.TipoElemento;
import tree.Tree;
import tree.TreeNode;
import tree.TreePrinter;

import java.util.List;

/**
 * Lógica del sistema. Une las dos estructuras:
 * - el árbol organiza País → Región → Ciudad → Categoría → Lugar;
 * - el grafo guarda las rutas entre los lugares turísticos (hojas del árbol).
 * Un lugar existe en el grafo solo si existe en el árbol.
 */
public class MapaTuristico {

    private final Tree<ElementoTuristico> jerarquia;
    private final Graph<String> rutas = new Graph<>();

    public MapaTuristico(String codigoPais, String nombrePais) {
        ElementoTuristico pais = new ElementoTuristico(codigoPais, nombrePais, TipoElemento.PAIS);
        jerarquia = new Tree<>(pais, ElementoTuristico::getCodigo);
    }

    // ---------------------- Parte jerárquica (árbol) ----------------------

    /**
     * Registra un elemento debajo de su padre. El tipo no se pide: se deduce
     * del padre (debajo de una ciudad solo puede ir una categoría, etc.).
     * Si el nuevo elemento es un lugar, también se agrega como vértice del grafo.
     */
    public ElementoTuristico registrar(String codigoPadre, String codigo, String nombre) {
        ElementoTuristico padre = buscarObligatorio(codigoPadre);
        TipoElemento tipo = padre.getTipo().tipoHijo();
        if (tipo == null) {
            throw new IllegalArgumentException(padre.getNombre() + " es un lugar y no puede tener elementos debajo");
        }
        ElementoTuristico nuevo = new ElementoTuristico(codigo, nombre, tipo);
        jerarquia.insertar(codigoPadre, nuevo);
        if (nuevo.esLugar()) {
            rutas.agregarVertice(nuevo.getCodigo());
        }
        return nuevo;
    }

    public ElementoTuristico buscar(String codigo) {
        TreeNode<ElementoTuristico> nodo = jerarquia.buscar(codigo);
        return nodo == null ? null : nodo.getData();
    }

    /** Cambia el nombre conservando el código, el padre y los hijos. */
    public void renombrar(String codigo, String nuevoNombre) {
        ElementoTuristico actual = buscarObligatorio(codigo);
        ElementoTuristico renombrado = new ElementoTuristico(actual.getCodigo(), nuevoNombre, actual.getTipo());
        jerarquia.modificar(codigo, renombrado);
    }

    /**
     * Elimina un elemento sin descendientes. Si es un lugar, también se quita
     * del grafo junto con todas sus rutas. Devuelve cuántas rutas se cancelaron.
     */
    public int eliminar(String codigo) {
        ElementoTuristico elemento = buscarObligatorio(codigo);
        int rutasCanceladas = elemento.esLugar() ? rutas.grado(elemento.getCodigo()) : 0;
        jerarquia.eliminar(codigo);
        if (elemento.esLugar()) {
            rutas.eliminarVertice(elemento.getCodigo());
        }
        return rutasCanceladas;
    }

    public String dibujarJerarquia() {
        return new TreePrinter<ElementoTuristico>(e -> e.toString()).dibujar(jerarquia.getRoot());
    }

    public List<ElementoTuristico> recorridoPreorden() { return jerarquia.recorridoPreorden(); }

    public List<List<ElementoTuristico>> recorridoPorNiveles() { return jerarquia.recorridoPorNiveles(); }

    public List<ElementoTuristico> hijos(String codigo) { return jerarquia.hijos(codigo); }

    public ElementoTuristico padre(String codigo) { return jerarquia.padre(codigo); }

    public int nivel(String codigo) { return jerarquia.nivel(codigo); }

    public int altura() { return jerarquia.altura(); }

    public int alturaDe(String codigo) { return jerarquia.altura(codigo); }

    /** Ubicación completa subiendo por los padres: "Lugar · Categoría · Ciudad · Región". */
    public String ubicacionCompleta(String codigo) {
        StringBuilder sb = new StringBuilder(buscarObligatorio(codigo).getNombre());
        ElementoTuristico padre = jerarquia.padre(codigo);
        while (padre != null && padre.getTipo() != TipoElemento.PAIS) {
            sb.append(" · ").append(padre.getNombre());
            padre = jerarquia.padre(padre.getCodigo());
        }
        return sb.toString();
    }

    private ElementoTuristico buscarObligatorio(String codigo) {
        ElementoTuristico elemento = buscar(codigo);
        if (elemento == null) {
            throw new IllegalArgumentException("No existe ningún elemento con el código " + codigo);
        }
        return elemento;
    }

    // ---------------------- Parte relacional (grafo) ----------------------

    /** Crea (o actualiza) una ruta entre dos lugares turísticos registrados en el árbol. */
    public void crearRuta(String origen, String destino, double km) {
        validarLugar(origen);
        validarLugar(destino);
        if (km <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que cero");
        }
        rutas.agregarConexion(origen.toUpperCase(), destino.toUpperCase(), km);
    }

    public boolean cancelarRuta(String origen, String destino) {
        validarLugar(origen);
        validarLugar(destino);
        return rutas.eliminarConexion(origen.toUpperCase(), destino.toUpperCase());
    }

    public List<Edge<String>> rutasDesde(String lugar) {
        validarLugar(lugar);
        return rutas.vecinos(lugar.toUpperCase());
    }

    public boolean existeRutaDirecta(String origen, String destino) {
        validarLugar(origen);
        validarLugar(destino);
        return rutas.existeConexionDirecta(origen.toUpperCase(), destino.toUpperCase());
    }

    public int cantidadRutas(String lugar) {
        validarLugar(lugar);
        return rutas.grado(lugar.toUpperCase());
    }

    public List<List<String>> explorarPorCercania(String inicio) {
        validarLugar(inicio);
        return rutas.bfs(inicio.toUpperCase());
    }

    public List<String> explorarEnProfundidad(String inicio) {
        validarLugar(inicio);
        return rutas.dfs(inicio.toUpperCase());
    }

    public Ruta<String> rutaConMenosParadas(String origen, String destino) {
        validarLugar(origen);
        validarLugar(destino);
        return rutas.caminoMenosConexiones(origen.toUpperCase(), destino.toUpperCase());
    }

    public Ruta<String> rutaMasCorta(String origen, String destino) {
        validarLugar(origen);
        validarLugar(destino);
        return rutas.rutaMasCorta(origen.toUpperCase(), destino.toUpperCase());
    }

    /** Grupos de lugares conectados entre sí (por ejemplo, los de una isla). */
    public List<List<String>> zonasConectadas() {
        return rutas.componentesConexos();
    }

    public int totalLugares() { return rutas.vertices().size(); }

    public int totalRutas() { return rutas.cantidadConexiones(); }

    public int totalElementos() { return jerarquia.recorridoPreorden().size(); }

    /** Un vértice del grafo debe ser un lugar (hoja) que exista en el árbol. */
    private void validarLugar(String codigo) {
        ElementoTuristico elemento = buscarObligatorio(codigo);
        if (!elemento.esLugar()) {
            throw new IllegalArgumentException(elemento.getNombre() + " no es un lugar turístico; las rutas son solo entre lugares");
        }
    }
}
