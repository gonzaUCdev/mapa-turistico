package ui;

import model.ElementoTuristico;
import service.MapaTuristico;

import java.util.List;

/** Menú de consola con la terminología del mapa turístico. */
public class MenuMapa {

    private final MapaTuristico mapa;
    private final Consola consola = new Consola();

    public MenuMapa(MapaTuristico mapa) {
        this.mapa = mapa;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            opcion = consola.leerEntero("Seleccione una opción: ");
            try {
                ejecutar(opcion);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("  ✗ " + e.getMessage());
            }
        } while (opcion != 0);
        System.out.println("¡Buen viaje!");
    }

    private void mostrarOpciones() {
        System.out.println();
        System.out.println("============ MAPA TURÍSTICO DE COLOMBIA ============");
        System.out.println(" JERARQUÍA (árbol)");
        System.out.println("  1. Registrar región, ciudad, categoría o lugar");
        System.out.println("  2. Ver mapa jerárquico");
        System.out.println("  3. Buscar elemento por código");
        System.out.println("  4. Ver recorridos de la jerarquía");
        System.out.println("  5. Consultar nivel, padre, hijos y altura");
        System.out.println("  6. Renombrar elemento");
        System.out.println("  7. Eliminar elemento");
        System.out.println(" RUTAS ENTRE LUGARES (grafo)");
        System.out.println("  8. Registrar lugar turístico en la red");
        System.out.println("  9. Crear o actualizar ruta entre lugares");
        System.out.println(" 10. Cancelar ruta");
        System.out.println(" 11. Ver rutas de un lugar");
        System.out.println(" 12. Verificar ruta directa");
        System.out.println(" 13. Explorar lugares por cercanía (BFS)");
        System.out.println(" 14. Explorar lugares en profundidad (DFS)");
        System.out.println(" 15. Buscar ruta con menos paradas");
        System.out.println(" 16. Calcular ruta más corta en km (Dijkstra)");
        System.out.println(" 17. Ver zonas turísticas conectadas");
        System.out.println(" 18. Información completa del sistema");
        System.out.println("  0. Salir");
    }

    private void ejecutar(int opcion) {
        switch (opcion) {
            case 1 -> registrarElemento();
            case 2 -> System.out.print(mapa.dibujarJerarquia());
            case 3 -> buscarElemento();
            case 4 -> mostrarRecorridos();
            case 5 -> consultarPropiedades();
            case 6 -> renombrar();
            case 7 -> eliminar();
            case 0 -> { }
            default -> System.out.println("  Opción no válida.");
        }
    }

    private void registrarElemento() {
        String padre = consola.leerTexto("Código del elemento padre: ");
        String codigo = consola.leerTexto("Código del nuevo elemento: ");
        String nombre = consola.leerTexto("Nombre: ");
        ElementoTuristico nuevo = mapa.registrar(padre, codigo, nombre);
        System.out.println("  ✓ " + nuevo.getTipo() + " registrado: " + nuevo
                + " (nivel " + mapa.nivel(nuevo.getCodigo()) + ")");
    }

    private void buscarElemento() {
        String codigo = consola.leerTexto("Código a buscar: ");
        ElementoTuristico e = mapa.buscar(codigo);
        if (e == null) {
            System.out.println("  ✗ No existe ningún elemento con el código " + codigo.toUpperCase());
        } else {
            System.out.println("  ✓ " + e.getTipo() + ": " + mapa.ubicacionCompleta(codigo)
                    + " (nivel " + mapa.nivel(codigo) + ")");
        }
    }

    private void mostrarRecorridos() {
        System.out.println("Recorrido en profundidad (preorden):");
        System.out.println("  " + nombres(mapa.recorridoPreorden()));
        System.out.println("Recorrido por niveles:");
        List<List<ElementoTuristico>> niveles = mapa.recorridoPorNiveles();
        for (int i = 0; i < niveles.size(); i++) {
            System.out.println("  Nivel " + i + ": " + nombres(niveles.get(i)));
        }
    }

    private void consultarPropiedades() {
        String codigo = consola.leerTexto("Código del elemento: ");
        ElementoTuristico e = mapa.buscar(codigo);
        if (e == null) {
            System.out.println("  ✗ No existe ningún elemento con el código " + codigo.toUpperCase());
            return;
        }
        ElementoTuristico padre = mapa.padre(codigo);
        System.out.println("  Elemento : " + e + " (" + e.getTipo() + ")");
        System.out.println("  Padre    : " + (padre == null ? "ninguno, es la raíz" : padre));
        System.out.println("  Hijos    : " + (mapa.hijos(codigo).isEmpty() ? "ninguno, es una hoja" : nombres(mapa.hijos(codigo))));
        System.out.println("  Nivel    : " + mapa.nivel(codigo));
        System.out.println("  Altura del subárbol: " + mapa.alturaDe(codigo));
        System.out.println("  Altura del árbol completo: " + mapa.altura());
    }

    private void renombrar() {
        String codigo = consola.leerTexto("Código del elemento: ");
        String nombre = consola.leerTexto("Nuevo nombre: ");
        mapa.renombrar(codigo, nombre);
        System.out.println("  ✓ Ahora se llama: " + mapa.buscar(codigo));
    }

    private void eliminar() {
        String codigo = consola.leerTexto("Código del elemento a eliminar: ");
        int rutas = mapa.eliminar(codigo);
        System.out.println("  ✓ Elemento eliminado." + (rutas > 0 ? " Se cancelaron " + rutas + " ruta(s)." : ""));
    }

    private String nombres(List<ElementoTuristico> elementos) {
        StringBuilder sb = new StringBuilder();
        for (ElementoTuristico e : elementos) {
            if (!sb.isEmpty()) {
                sb.append(" → ");
            }
            sb.append(e.getNombre());
        }
        return sb.toString();
    }
}
