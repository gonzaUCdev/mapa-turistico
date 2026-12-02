package tree;

import java.util.List;
import java.util.function.Function;

/**
 * Dibuja un árbol en texto con ramas (├── └── │) para que la jerarquía
 * se pueda leer directamente en la consola.
 */
public class TreePrinter<T> {

    private final Function<T, String> formato;

    public TreePrinter(Function<T, String> formato) {
        this.formato = formato;
    }

    public String dibujar(TreeNode<T> raiz) {
        StringBuilder sb = new StringBuilder();
        sb.append(formato.apply(raiz.getData())).append('\n');
        dibujarHijos(raiz, "", sb);
        return sb.toString();
    }

    private void dibujarHijos(TreeNode<T> nodo, String prefijo, StringBuilder sb) {
        List<TreeNode<T>> hijos = nodo.getChildren();
        for (int i = 0; i < hijos.size(); i++) {
            boolean esUltimo = i == hijos.size() - 1;
            TreeNode<T> hijo = hijos.get(i);
            sb.append(prefijo)
              .append(esUltimo ? "└── " : "├── ")
              .append(formato.apply(hijo.getData()))
              .append('\n');
            dibujarHijos(hijo, prefijo + (esUltimo ? "    " : "│   "), sb);
        }
    }
}
