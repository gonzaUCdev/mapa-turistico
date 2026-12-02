package ui;

import java.util.Scanner;

/** Lectura de datos por teclado con validación básica. */
public class Consola {

    private final Scanner scanner = new Scanner(System.in);
    // Si la entrada viene de un archivo (pruebas), se muestra lo leído para que quede en la salida
    private final boolean mostrarEntrada = System.console() == null;

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            return "0";
        }
        String linea = scanner.nextLine().trim();
        if (mostrarEntrada) {
            System.out.println(linea);
        }
        return linea;
    }

    public int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("  Escriba un número entero.");
            }
        }
    }

    public double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("  Escriba un número válido.");
            }
        }
    }
}
