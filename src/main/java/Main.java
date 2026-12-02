import service.DatosIniciales;
import service.MapaTuristico;
import ui.MenuMapa;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Punto de entrada: carga los datos de prueba y abre el menú. */
public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        MapaTuristico mapa = DatosIniciales.crearMapa();
        new MenuMapa(mapa).iniciar();
    }
}
