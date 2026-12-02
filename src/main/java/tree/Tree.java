package tree;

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
}
