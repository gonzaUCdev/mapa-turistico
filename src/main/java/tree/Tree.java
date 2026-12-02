package tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.function.Function;

/**
 * Árbol general genérico. Cada nodo se identifica con una clave de texto
 * que se obtiene del dato mediante la función {@code identificador}.
 */
public class Tree<T> {

    private final TreeNode<T> root;
    private final Function<T, String> identificador;

    public Tree(T datoRaiz, Function<T, String> identificador) {
        this.root = new TreeNode<>(datoRaiz);
        this.identificador = identificador;
    }

    public TreeNode<T> getRoot() { return root; }

    /** Agrega un dato como hijo del nodo cuyo identificador es idPadre. */
    public TreeNode<T> insertar(String idPadre, T dato) {
        TreeNode<T> padre = buscar(idPadre);
        if (padre == null) {
            throw new IllegalArgumentException("No existe el elemento padre " + idPadre);
        }
        if (buscar(identificador.apply(dato)) != null) {
            throw new IllegalArgumentException("Ya existe un elemento con el código " + identificador.apply(dato));
        }
        TreeNode<T> nuevo = new TreeNode<>(dato);
        padre.addChild(nuevo);
        return nuevo;
    }

    /**
     * Reemplaza el dato de un nodo sin tocar sus enlaces (padre e hijos).
     * El nuevo dato debe conservar el mismo identificador.
     */
    public void modificar(String id, T nuevoDato) {
        TreeNode<T> nodo = buscarObligatorio(id);
        if (!identificador.apply(nuevoDato).equalsIgnoreCase(id)) {
            throw new IllegalArgumentException("El identificador no se puede cambiar");
        }
        nodo.setData(nuevoDato);
    }

    /**
     * Política de eliminación: solo se eliminan nodos sin descendientes.
     * Si el nodo tiene hijos, primero hay que eliminar esos hijos.
     */
    public T eliminar(String id) {
        TreeNode<T> nodo = buscarObligatorio(id);
        if (nodo.isRoot()) {
            throw new IllegalStateException("No se puede eliminar la raíz");
        }
        if (!nodo.isLeaf()) {
            throw new IllegalStateException(id + " tiene " + nodo.getChildren().size()
                    + " elemento(s) dependiente(s); elimínelos primero");
        }
        nodo.getParent().removeChild(nodo);
        return nodo.getData();
    }

    private TreeNode<T> buscarObligatorio(String id) {
        TreeNode<T> nodo = buscar(id);
        if (nodo == null) {
            throw new IllegalArgumentException("No existe el elemento " + id);
        }
        return nodo;
    }

    /** Busca un nodo por su identificador recorriendo el árbol en profundidad. */
    public TreeNode<T> buscar(String id) {
        return buscar(root, id);
    }

    private TreeNode<T> buscar(TreeNode<T> actual, String id) {
        if (identificador.apply(actual.getData()).equalsIgnoreCase(id)) {
            return actual;
        }
        for (TreeNode<T> hijo : actual.getChildren()) {
            TreeNode<T> encontrado = buscar(hijo, id);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    /** Hijos directos del nodo indicado. */
    public List<T> hijos(String id) {
        List<T> resultado = new ArrayList<>();
        for (TreeNode<T> hijo : buscarObligatorio(id).getChildren()) {
            resultado.add(hijo.getData());
        }
        return resultado;
    }

    /** Padre directo del nodo (null si es la raíz). */
    public T padre(String id) {
        TreeNode<T> padre = buscarObligatorio(id).getParent();
        return padre == null ? null : padre.getData();
    }

    /** Nivel = cantidad de saltos desde el nodo hasta la raíz (la raíz es nivel 0). */
    public int nivel(String id) {
        int nivel = 0;
        TreeNode<T> actual = buscarObligatorio(id);
        while (actual.getParent() != null) {
            actual = actual.getParent();
            nivel++;
        }
        return nivel;
    }

    /** Altura del árbol completo. */
    public int altura() {
        return altura(root);
    }

    /** Altura del subárbol que empieza en el nodo indicado. */
    public int altura(String id) {
        return altura(buscarObligatorio(id));
    }

    /** Una hoja tiene altura 0; un nodo vale 1 + la mayor altura de sus hijos. */
    private int altura(TreeNode<T> nodo) {
        int mayor = -1;
        for (TreeNode<T> hijo : nodo.getChildren()) {
            mayor = Math.max(mayor, altura(hijo));
        }
        return mayor + 1;
    }

    /**
     * Recorrido en profundidad (preorden): primero el nodo, luego cada hijo
     * completo de izquierda a derecha. Baja por una rama antes de pasar a la siguiente.
     */
    public List<T> recorridoPreorden() {
        List<T> resultado = new ArrayList<>();
        preorden(root, resultado);
        return resultado;
    }

    private void preorden(TreeNode<T> nodo, List<T> resultado) {
        resultado.add(nodo.getData());
        for (TreeNode<T> hijo : nodo.getChildren()) {
            preorden(hijo, resultado);
        }
    }

    /**
     * Recorrido por niveles: usa una cola para visitar primero todos los nodos
     * del nivel 0, luego los del nivel 1, y así sucesivamente.
     */
    public List<List<T>> recorridoPorNiveles() {
        List<List<T>> niveles = new ArrayList<>();
        Queue<TreeNode<T>> cola = new ArrayDeque<>();
        cola.add(root);
        while (!cola.isEmpty()) {
            int nodosEnEsteNivel = cola.size();
            List<T> nivelActual = new ArrayList<>();
            for (int i = 0; i < nodosEnEsteNivel; i++) {
                TreeNode<T> nodo = cola.poll();
                nivelActual.add(nodo.getData());
                cola.addAll(nodo.getChildren());
            }
            niveles.add(nivelActual);
        }
        return niveles;
    }
}
