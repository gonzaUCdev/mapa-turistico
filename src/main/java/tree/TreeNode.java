package tree;

import java.util.ArrayList;
import java.util.List;

/**
 * Nodo de un árbol general: guarda un dato, una referencia a su padre
 * y una lista con todos sus hijos (puede tener cualquier cantidad).
 */
public class TreeNode<T> {

    private T data;
    private TreeNode<T> parent;
    private final List<TreeNode<T>> children = new ArrayList<>();

    public TreeNode(T data) {
        this.data = data;
    }

    public void addChild(TreeNode<T> child) {
        child.parent = this;
        children.add(child);
    }

    public boolean removeChild(TreeNode<T> child) {
        boolean eliminado = children.remove(child);
        if (eliminado) {
            child.parent = null;
        }
        return eliminado;
    }

    public boolean isLeaf() { return children.isEmpty(); }

    public boolean isRoot() { return parent == null; }

    public T getData() { return data; }

    public void setData(T data) { this.data = data; }

    public TreeNode<T> getParent() { return parent; }

    public List<TreeNode<T>> getChildren() { return children; }
}
