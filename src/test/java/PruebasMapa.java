import graph.Ruta;
import service.DatosIniciales;
import service.MapaTuristico;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Pruebas automáticas sin librerías externas: cada caso imprime OK o FALLA.
 * Ejecutar con ./test.sh
 */
public class PruebasMapa {

    private static int fallas = 0;

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        pruebasArbol();
        pruebasGrafo();
        System.out.println(fallas == 0 ? "\nTodas las pruebas pasaron" : "\n" + fallas + " prueba(s) fallaron");
        System.exit(fallas == 0 ? 0 : 1);
    }

    private static void pruebasArbol() {
        System.out.println("== Árbol ==");
        MapaTuristico m = DatosIniciales.crearMapa();
        verificar("el árbol tiene 38 elementos", m.totalElementos() == 38);
        verificar("la altura del árbol es 4", m.altura() == 4);
        verificar("Cartagena está en el nivel 2", m.nivel("CTG") == 2);
        verificar("el padre de Minca es Naturaleza", m.padre("MIN").getCodigo().equals("SMR-NAT"));
        verificar("Cartagena tiene 2 categorías hijas", m.hijos("CTG").size() == 2);
        verificar("buscar un código inexistente devuelve null", m.buscar("XYZ") == null);

        m.registrar("CTG-HIS", "TCA", "Torre del Reloj");
        verificar("el nuevo lugar queda en el nivel 4", m.nivel("TCA") == 4);
        verificar("el nuevo lugar también es vértice del grafo", m.totalLugares() == 19);

        lanzaError("no se elimina una ciudad con categorías", () -> m.eliminar("CTG"));
        m.renombrar("MAL", "Gran Malecón del Río");
        verificar("renombrar conserva el padre", m.padre("MAL").getCodigo().equals("BAQ-CUL"));

        // Preorden baja por la primera rama; por niveles respeta la distancia a la raíz
        verificar("preorden: después de Colombia viene Región Caribe",
                m.recorridoPreorden().get(1).getCodigo().equals("CAR"));
        verificar("por niveles: el nivel 1 tiene las 3 regiones",
                m.recorridoPorNiveles().get(1).size() == 3);
    }

    private static void pruebasGrafo() {
        System.out.println("== Grafo ==");
        MapaTuristico m = DatosIniciales.crearMapa();
        verificar("hay 18 lugares y 24 rutas", m.totalLugares() == 18 && m.totalRutas() == 24);
        verificar("Plaza Botero tiene grado 5", m.cantidadRutas("PBO") == 5);
        verificar("existe ruta directa CAM - CSF", m.existeRutaDirecta("CAM", "CSF"));
        verificar("la ruta es no dirigida (CSF - CAM)", m.existeRutaDirecta("CSF", "CAM"));
        verificar("no existe ruta directa CAM - TAY", !m.existeRutaDirecta("CAM", "TAY"));

        List<List<String>> bfs = m.explorarPorCercania("CAM");
        List<String> dfs = m.explorarEnProfundidad("CAM");
        verificar("BFS y DFS visitan los mismos 15 lugares", dfs.size() == 15
                && bfs.stream().mapToInt(List::size).sum() == 15);
        verificar("BFS y DFS producen órdenes diferentes", !bfs.get(1).get(4).equals(dfs.get(4)));

        Ruta<String> menosParadas = m.rutaConMenosParadas("TAY", "PBO");
        Ruta<String> masCorta = m.rutaMasCorta("TAY", "PBO");
        verificar("TAY → PBO con menos paradas usa 3 conexiones", menosParadas.paradas() == 3);
        verificar("Dijkstra encuentra 865 km aunque haga más paradas",
                masCorta.distanciaTotal() == 865 && masCorta.paradas() == 5);
        verificar("no hay ruta del continente a San Andrés", !m.rutaMasCorta("CAM", "JCY").existe());
        verificar("hay 2 zonas conectadas", m.zonasConectadas().size() == 2);

        int canceladas = m.eliminar("PBO");
        verificar("eliminar Plaza Botero cancela sus 5 rutas", canceladas == 5 && m.totalRutas() == 19);
        lanzaError("no se crea ruta hacia una ciudad", () -> m.crearRuta("CAM", "BOG", 10));
    }

    private static void verificar(String descripcion, boolean condicion) {
        System.out.println((condicion ? "  OK    " : "  FALLA ") + descripcion);
        if (!condicion) {
            fallas++;
        }
    }

    private static void lanzaError(String descripcion, Runnable accion) {
        try {
            accion.run();
            verificar(descripcion, false);
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(descripcion + " → \"" + e.getMessage() + "\"", true);
        }
    }
}
