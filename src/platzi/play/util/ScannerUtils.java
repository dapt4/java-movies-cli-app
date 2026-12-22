package platzi.play.util;

import platzi.play.contenido.Genero;

import java.util.Locale;
import java.util.Scanner;

public class ScannerUtils {
    public static final Scanner SCANNER = new Scanner(System.in).useLocale(Locale.US);

    public static String capturarTexto(String mensaje) {
        System.out.println(mensaje + ": ");
        return SCANNER.nextLine();
    }

    public static int capturarInt(String mensaje) {
        System.out.println(mensaje);
        while (!SCANNER.hasNextInt()) {
            System.out.println("Dato no aceptado. " + mensaje);
            SCANNER.next();
        }
        int dato = SCANNER.nextInt();
        SCANNER.nextLine();
        return dato;
    }

    public static double capturarDecimal(String mensaje) {
        Double result = null;
        System.out.println(mensaje + ": ");
//        double dato = scanner.nextDouble(); //se cambia para que acepte . o , por igual
        while (!(result instanceof Double)) {
            String dato = SCANNER.nextLine().trim().replace(',', '.');
            try {
                result = Double.parseDouble(dato);
            } catch (NumberFormatException e) {
//                throw new RuntimeException(e);
                System.out.println("Valor no válido, inténtalo de nuevo:");
            }
        }
        return result;
    }

    public static Genero capturarGenero(String mensaje) {
        while (true) {
            System.out.println(mensaje + ", opciones: ");
            for (Genero gen  :  Genero.values()){
                System.out.println("- " + gen.name());
            }
            String entrada = SCANNER.nextLine();
            try {
                return Genero.valueOf(entrada.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Genero no aceptado. " + mensaje + ": ");
            }

        }
    }
}
