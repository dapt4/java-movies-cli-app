package platzi.play.util;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static final String FILE = "contenido.txt";
    public static final String REGEX = "\\|";
    public static final String SEPARADOR = "|";

    public static void escribirContenido(Pelicula pe) {
        String linea = String.join(SEPARADOR,
                pe.getTitulo(),
                String.valueOf(pe.getDuracion()),
                pe.getGenero().name(),
                String.valueOf(pe.getCalificacion()),
                pe.getFechaEstreno().toString()
        );
        try {
            Files.writeString(Paths.get(FILE),
                    linea + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo el fichero " + e.getMessage());
        }
    }

    public static List<Pelicula> leerContenido() {
        List<Pelicula> contenido = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(FILE));
            lineas.forEach(linea -> {
                String[] datos = linea.split(REGEX);
                if (datos.length == 5) {
                    String titulo = datos[0];
                    int duracion = Integer.parseInt(datos[1]);
                    Genero genero = Genero.valueOf(datos[2].toUpperCase());
                    Double calificacion = datos[3].isBlank() ? 0.0 : Double.parseDouble(datos[3]);
                    LocalDate fechaEstreno = LocalDate.parse(datos[4]);
                    var pelicula = new Pelicula(titulo, duracion, genero, calificacion);
                    pelicula.setFechaEstreno(fechaEstreno);
                    contenido.add(pelicula);
                }
            });
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
        }
        return contenido;
    }
}
