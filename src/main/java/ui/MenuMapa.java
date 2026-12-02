package ui;

import graph.Edge;
import graph.Ruta;
import model.ElementoTuristico;
import model.TipoElemento;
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
            case 8 -> registrarLugar();
            case 9 -> crearRuta();
            case 10 -> cancelarRuta();
            case 11 -> verRutas();
            case 12 -> verificarRutaDirecta();
            case 13 -> explorarBfs();
            case 14 -> explorarDfs();
            case 15 -> rutaMenosParadas();
            case 16 -> rutaMasCorta();
            case 17 -> zonasConectadas();
            case 18 -> informacionCompleta();
            case 0 -> { }
            default -> System.out.println("  Opción no válida.");
        }
    }

    private void registrarElemento() {
        String padre = consola.leerTexto("Código del elemento padre: ");
        String codigo = consola.leerTexto("Código del nuevo elemento: ");
        String nombre = consola.leerTexto("Nombre: ");
        ElementoTuristico nuevo = mapa.registrar(padre, codigo, nombre);
        System.out.println("  ✓ Registrado como " + nuevo.getTipo() + ": " + nuevo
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

    // ------------------------------ Rutas ------------------------------

    private void registrarLugar() {
        String categoria = consola.leerTexto("Código de la categoría donde va el lugar: ");
        ElementoTuristico padre = mapa.buscar(categoria);
        if (padre == null || padre.getTipo() != TipoElemento.CATEGORIA) {
            System.out.println("  ✗ " + categoria.toUpperCase() + " no es una categoría turística");
            return;
        }
        String codigo = consola.leerTexto("Código del lugar: ");
        String nombre = consola.leerTexto("Nombre del lugar: ");
        mapa.registrar(categoria, codigo, nombre);
        System.out.println("  ✓ Lugar agregado al árbol y a la red: " + mapa.ubicacionCompleta(codigo));
    }

    private void crearRuta() {
        String origen = consola.leerTexto("Lugar de origen: ");
        String destino = consola.leerTexto("Lugar de destino: ");
        double km = consola.leerDecimal("Distancia en km: ");
        boolean yaExistia = mapa.existeRutaDirecta(origen, destino);
        mapa.crearRuta(origen, destino, km);
        System.out.println("  ✓ Ruta " + (yaExistia ? "actualizada" : "creada") + ": "
                + nombre(origen) + " ↔ " + nombre(destino) + " (" + formatoKm(km) + ")");
    }

    private void cancelarRuta() {
        String origen = consola.leerTexto("Lugar de origen: ");
        String destino = consola.leerTexto("Lugar de destino: ");
        boolean cancelada = mapa.cancelarRuta(origen, destino);
        System.out.println(cancelada ? "  ✓ Ruta cancelada" : "  ✗ No existía una ruta directa entre esos lugares");
    }

    private void verRutas() {
        String lugar = consola.leerTexto("Código del lugar: ");
        System.out.println("  Rutas desde " + mapa.ubicacionCompleta(lugar) + " (grado " + mapa.cantidadRutas(lugar) + "):");
        for (Edge<String> ruta : mapa.rutasDesde(lugar)) {
            System.out.println("   ↔ " + nombre(ruta.getDestination()) + " · " + formatoKm(ruta.getWeight()));
        }
    }

    private void verificarRutaDirecta() {
        String origen = consola.leerTexto("Lugar de origen: ");
        String destino = consola.leerTexto("Lugar de destino: ");
        System.out.println(mapa.existeRutaDirecta(origen, destino)
                ? "  ✓ Sí hay ruta directa entre " + nombre(origen) + " y " + nombre(destino)
                : "  ✗ No hay ruta directa entre " + nombre(origen) + " y " + nombre(destino));
    }

    private void explorarBfs() {
        String inicio = consola.leerTexto("Lugar de inicio: ");
        List<List<String>> niveles = mapa.explorarPorCercania(inicio);
        for (int i = 0; i < niveles.size(); i++) {
            System.out.println("  A " + i + " parada(s): " + nombresLugares(niveles.get(i), ", "));
        }
    }

    private void explorarDfs() {
        String inicio = consola.leerTexto("Lugar de inicio: ");
        System.out.println("  " + nombresLugares(mapa.explorarEnProfundidad(inicio), " → "));
    }

    private void rutaMenosParadas() {
        String origen = consola.leerTexto("Lugar de origen: ");
        String destino = consola.leerTexto("Lugar de destino: ");
        mostrarRuta(mapa.rutaConMenosParadas(origen, destino));
    }

    private void rutaMasCorta() {
        String origen = consola.leerTexto("Lugar de origen: ");
        String destino = consola.leerTexto("Lugar de destino: ");
        mostrarRuta(mapa.rutaMasCorta(origen, destino));
    }

    private void zonasConectadas() {
        List<List<String>> zonas = mapa.zonasConectadas();
        System.out.println("  Hay " + zonas.size() + " zona(s) turística(s) conectada(s):");
        for (int i = 0; i < zonas.size(); i++) {
            System.out.println("   Zona " + (i + 1) + " (" + zonas.get(i).size() + " lugares): "
                    + nombresLugares(zonas.get(i), ", "));
        }
    }

    private void informacionCompleta() {
        System.out.print(mapa.dibujarJerarquia());
        System.out.println("Elementos en el árbol: " + mapa.totalElementos() + " · Altura: " + mapa.altura());
        System.out.println("Lugares en la red: " + mapa.totalLugares() + " · Rutas: " + mapa.totalRutas());
        zonasConectadas();
    }

    private void mostrarRuta(Ruta<String> ruta) {
        if (!ruta.existe()) {
            System.out.println("  ✗ No hay forma de llegar entre esos lugares");
            return;
        }
        System.out.println("  " + nombresLugares(ruta.camino(), " → "));
        System.out.println("  Paradas: " + ruta.paradas() + " · Distancia total: " + formatoKm(ruta.distanciaTotal()));
    }

    private String nombre(String codigo) {
        ElementoTuristico e = mapa.buscar(codigo);
        return e == null ? codigo : e.getNombre();
    }

    private String nombresLugares(List<String> codigos, String separador) {
        StringBuilder sb = new StringBuilder();
        for (String codigo : codigos) {
            if (!sb.isEmpty()) {
                sb.append(separador);
            }
            sb.append(nombre(codigo));
        }
        return sb.toString();
    }

    private String formatoKm(double km) {
        return (km == Math.floor(km) ? String.valueOf((long) km) : String.valueOf(km)) + " km";
    }
}
