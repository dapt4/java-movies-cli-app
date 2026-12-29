package platzi.play;

import platzi.play.contenido.*;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.plataforma.Plataforma;
import platzi.play.util.FileUtils;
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
    public static final int REPRODUCIR = 6;
    public static final int BUSCAR_POR_TIPO = 7;
    public static final int ELIMINAR = 8;
    public static final int SALIR = 9;

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        System.out.println(NOMBRE_PLATAFORMA + " v: " + VERSION);
        cargarPeliculas(plataforma);
        System.out.println("Mas de " + plataforma.getDuracionTotal() + " minutos de contenido ");
        plataforma.getContenidoPromocionable()
                .forEach(pro -> System.out.println(pro.promocionar()));
        while (true) {
            int opcionElegida = ScannerUtils.capturarInt("""
                    Ingrese una de las siguientes opciones:
                    1. Agregar contenido
                    2. mostrar todo
                    3. buscar por titulo
                    4. Buscar por genero
                    5. Ver los 5 populares
                    6. Reproducir
                    7. Buscar por tipo
                    8. Eliminar
                    9. Salir
                    """
            );
            System.out.println("Opcion elegida: " + opcionElegida);
            switch (opcionElegida) {
                case AGREGAR -> {
                    int tipoDeContenido = ScannerUtils.capturarInt("Que tipo de contenido quieres agregar? \n 1. Pelicula \n 2. Cocumental");
                    String nombre = ScannerUtils.capturarTexto("Cual es el nombre del contenido?");
                    Genero genero = ScannerUtils.capturarGenero("Genero del contenido");
                    int duracion = ScannerUtils.capturarInt("duracion del contenido");
                    double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");
                    try {
                        Contenido cont = null;
                        if (tipoDeContenido == 1) {
                            cont = new Pelicula(nombre, duracion, genero, calificacion);
                        } else if (tipoDeContenido == 2) {
                            String narrador = ScannerUtils.capturarTexto("Narrador del documental?");
                            cont = new Documental(nombre, duracion, genero, calificacion, narrador);
                        } else {
                            System.out.println("Opcion invalia");
                        }
                        if (cont != null) {
                            plataforma.agregar(cont);
                        }
                    } catch (PeliculaExistenteException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case MOSTRAR_TODO -> {
                    List<ResumenContenido> resumenes = plataforma.getResumenes();
                    resumenes.forEach(res -> System.out.println(res.toString()));
                }
                case BUSCAR_POR_TITULO -> {
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a buscar");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreBuscado);
                    if (contenido != null) {
                        System.out.println(contenido.obtenerFichaTecnica());
                    } else {
                        System.out.println("El nombre: " + nombreBuscado + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case BUSCAR_POR_TIPO -> {
                    String type = ScannerUtils.capturarTexto("Que tipo de contenido desea: \n - PELICULA \n - DOCUMENTAL");
                    if (type.equalsIgnoreCase("PELICULA")) {
                        List<Pelicula> peliculas = plataforma.getPeliculas();
                        peliculas.forEach(peli -> System.out.println(peli.obtenerFichaTecnica()));
                    } else if (type.equalsIgnoreCase("DOCUMENTAL")) {
                        List<Documental> documentales = plataforma.getDicumentales();
                        documentales.forEach(doc -> System.out.println(doc.obtenerFichaTecnica()));
                    } else {
                        System.out.println("El tipo: " + type + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case BUSCAR_POR_GENERO -> {
                    Genero genero = ScannerUtils.capturarGenero("Indicque el genero que desea buscar");
                    List<Contenido> listaGenero = plataforma.buscarPorGenero(genero);
                    if (listaGenero != null) {
                        System.out.println(listaGenero.size() + " encontrados para el genero " + genero);
                        listaGenero.forEach(pelicula -> System.out.println(pelicula.obtenerFichaTecnica() + "\n"));
                    } else {
                        System.out.println("El genero: " + genero + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case REPRODUCIR -> {
                    String titulo = ScannerUtils.capturarTexto("Titulo del contenido a reproducir");
                    Contenido contenido = plataforma.buscarPorTitulo(titulo);
                    if (contenido != null) {
                        plataforma.reproducir(contenido);
                    } else {
                        System.out.println("No se ha encontrado el contenido " + titulo);
                    }
                }
                case ELIMINAR -> {
                    String nombreAEliminar = ScannerUtils.capturarTexto("Nombre del contenido a borrar");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreAEliminar);
                    if (contenido != null) {
                        plataforma.eliminar(contenido);
                        System.out.println("Eliminado satisfactoriamente");
                    } else {
                        System.out.println("El nombre: " + nombreAEliminar + " no existe dentro de " + plataforma.getNombre());
                    }
                }
                case VER_POPULARES -> {
                    final int cantidad = ScannerUtils.capturarInt("Indique la cantidad de elementos a visualizar");
                    List<Contenido> populares = plataforma.getPopulares(cantidad);
                    populares.forEach(pelicula -> System.out.println(pelicula.getTitulo() + " con calificacion de: " + pelicula.getCalificacion()));
                }
                case SALIR -> System.exit(0);
            }
        }
    }

    private static void cargarPeliculas(Plataforma plataforma) {
        plataforma.getContenido().addAll(FileUtils.leerContenido());
    }
}
