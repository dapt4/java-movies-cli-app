package platzi.play;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.plataforma.Plataforma;
import platzi.play.util.ScannerUtils;

import java.util.List;

public class Main {
    public static final String NOMBRE_PLATAFORMA = "Platzi Play";
    public static final String VERSION = "1.0.0";
    public static final int AGREGAR = 1;
    public static final int MOSTRAR_TODO = 2;
    public static final int BUSCAR_POR_TITULO = 3;
    public static final int BUSCAR_POR_GENERO = 4;
    public static final int VER_POPULARES = 5;
    public static final int ELIMINAR = 6;
    public static final int SALIR = 7;

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        System.out.println(NOMBRE_PLATAFORMA + " v: " + VERSION);
        cargarPeliculas(plataforma);
        System.out.println("Mas de " + plataforma.getDuracionTotal() + " minutos de contenido ");
        while (true) {
            int opcionElegida = ScannerUtils.capturarInt("""
                    Ingrese una de las siguientes opciones:
                    1. Agregar contenido
                    2. mostrar todo
                    3. buscar por titulo
                    4. Buscar por genero
                    5. Ver los 5 populares
                    6. Eliminar
                    7. Salir
                    """
            );
            System.out.println("Opcion elegida: " + opcionElegida);
            switch (opcionElegida) {
                case AGREGAR -> {
                    String nombre = ScannerUtils.capturarTexto("Cual es el nombre del contenido?");
                    Genero genero = ScannerUtils.capturarGenero("Genero del contenido");
                    int duracion = ScannerUtils.capturarInt("duracion del contenido");
                    double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");
                    Pelicula pelicula = new Pelicula(nombre, duracion, genero, calificacion);
                    try {
                        plataforma.agregar(pelicula);
                    } catch(PeliculaExistenteException e){
                        System.out.println(e.getMessage());
                    }
                }
                case MOSTRAR_TODO -> {
                    List<String> titullos = plataforma.getTitulos();
                    titullos.forEach(System.out::println);
                }
                case BUSCAR_POR_TITULO -> {
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a buscar");
                    Pelicula pelicula = plataforma.buscarPorTitulo(nombreBuscado);
                    if (pelicula != null) {
                        System.out.println(pelicula.obtenerFichaTecnica());
                    } else {
                        System.out.println("El nombre: " + nombreBuscado + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case BUSCAR_POR_GENERO -> {
                    Genero genero = ScannerUtils.capturarGenero("Indicque el genero que desea buscar");
                    List<Pelicula> listaGenero = plataforma.buscarPorGenero(genero);
                    if (listaGenero != null) {
                        System.out.println(listaGenero.size() + " encontrados para el genero " + genero);
                        listaGenero.forEach(pelicula -> System.out.println(pelicula.obtenerFichaTecnica() + "\n"));
                    } else {
                        System.out.println("El genero: " + genero + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case ELIMINAR -> {
                    String nombreAEliminar = ScannerUtils.capturarTexto("Nombre del contenido a borrar");
                    Pelicula pelicula = plataforma.buscarPorTitulo(nombreAEliminar);
                    if (pelicula != null) {
                        plataforma.eliminar(pelicula);
                        System.out.println("Eliminado satisfactoriamente");
                    } else {
                        System.out.println("El nombre: " + nombreAEliminar + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case VER_POPULARES -> {
                    final int cantidad = ScannerUtils.capturarInt("Indique la cantidad de elementos a visualizar");
                    List<Pelicula> populares = plataforma.getPopulares(cantidad);
                    populares.forEach(pelicula -> System.out.println(pelicula.getTitulo() + " con calificacion de: " + pelicula.getCalificacion()));
                }
                case SALIR -> System.exit(0);
            }
        }
    }

    private static void cargarPeliculas(Plataforma plataforma) {
        plataforma.agregar(new Pelicula("shrek", 90, Genero.ANIMADA));
        plataforma.agregar(new Pelicula("Inception", 140, Genero.CIENCIA_FICCION));
        plataforma.agregar(new Pelicula("Titanic", 195, Genero.DRAMA, 4.6));
        plataforma.agregar(new Pelicula("John Wick", 101, Genero.ACCION));
        plataforma.agregar(new Pelicula("El Conjuro", 112, Genero.TERROR, 3.0));
        plataforma.agregar(new Pelicula("Coco", 105, Genero.ANIMADA, 4.7));
        plataforma.agregar(new Pelicula("Interestellar", 169, Genero.CIENCIA_FICCION, 5));
        plataforma.agregar(new Pelicula("Joker", 122, Genero.DRAMA));
        plataforma.agregar(new Pelicula("Toy story", 81, Genero.ANIMADA, 4.5));
        plataforma.agregar(new Pelicula("Avengers: Endgame", 181, Genero.ACCION, 3.9));
    }
}
