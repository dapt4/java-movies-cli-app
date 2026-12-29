package platzi.play.util;

import platzi.play.contenido.Documental;
import platzi.play.contenido.Genero;
import platzi.play.contenido.Contenido;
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

    public static void escribirContenido(Contenido cont) {
        String type = cont instanceof Documental ? "DOCUMENTAL" : "PELICULA";
        String linea = String.join(SEPARADOR,
                type,
                cont.getTitulo(),
                String.valueOf(cont.getDuracion()),
                cont.getGenero().name(),
                String.valueOf(cont.getCalificacion()),
                cont.getFechaEstreno().toString()
        );
        if(type.equals("DOCUMENTAL")){
            Documental doc = (Documental) cont;
            linea = linea + SEPARADOR + doc.getNarrador();
        }
        try {
            Files.writeString(Paths.get(FILE),
                    linea + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error escribiendo el fichero " + e.getMessage());
        }
    }

    public static List<Contenido> leerContenido() {
        List<Contenido> contenido = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(FILE));
            lineas.forEach(linea -> {
                String[] datos = linea.split(REGEX);
                String type = datos[0];
                String titulo = datos[1];
                int duracion = Integer.parseInt(datos[2]);
                Genero genero = Genero.valueOf(datos[3].toUpperCase());
                Double calificacion = datos[4].isBlank() ? 0.0 : Double.parseDouble(datos[4]);
                LocalDate fechaEstreno = LocalDate.parse(datos[5]);
                Contenido cont = null;
                if (type.equals("PELICULA")) {
                    cont = new Pelicula(titulo, duracion, genero, calificacion);
                    cont.setFechaEstreno(fechaEstreno);
                } else if (type.equals("DOCUMENTAL")) {
                    String narrador = datos[6];
                    cont = new Documental(titulo, duracion, genero, calificacion, narrador);
                    cont.setFechaEstreno(fechaEstreno);
                }
                if (cont != null) contenido.add(cont);
            });
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
        }
        return contenido;
    }
}
