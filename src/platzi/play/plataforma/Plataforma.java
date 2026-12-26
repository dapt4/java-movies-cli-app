package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;
import platzi.play.contenido.Genero;
import platzi.play.contenido.ResumenContenido;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.util.FileUtils;

import java.util.*;

public class Plataforma {
    private final String nombre;
    private final List<Pelicula> contenido; // agregacion
    private Map<Pelicula, Integer> visualizaciones;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
        this.visualizaciones = new HashMap<>();
    }

    public void agregar(Pelicula pelicula) {
        Pelicula peli = this.buscarPorTitulo(pelicula.getTitulo());
        if (peli != null) {
            throw new PeliculaExistenteException(pelicula.getTitulo());
        }
        FileUtils.escribirContenido(pelicula);
        contenido.add(pelicula);
    }

    private int contarVisualizaciones(Pelicula pelicula){
        int conteo = visualizaciones.getOrDefault(pelicula, 0);
        visualizaciones.put(pelicula, conteo +1);
        return conteo;
    }

    public void reproducir(Pelicula peli) {
        int conteo = this.contarVisualizaciones(peli);
        System.out.println(peli.getTitulo() + " ha sido reproducido " + conteo + " vez(es)");
        peli.reproducir();
    }

    public List<String> getTitulos() {
//        contenido.forEach(pelicula -> System.out.println(pelicula.getTitulo()));
        return contenido.stream()
                .map(Pelicula::getTitulo)
                .toList();
    }

    public List<ResumenContenido> getResumenes() {
        return contenido.stream()
                .map(pelicula -> new ResumenContenido(pelicula.getTitulo(),
                        pelicula.getDuracion(),
                        pelicula.getGenero()))
                .toList();
    }


    public Pelicula buscarPorTitulo(String titulo) {
        return contenido.stream()
                .filter(pelicula -> pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public List<Pelicula> getPopulares(int cantidad) {
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Pelicula::getCalificacion).reversed())
                .limit(cantidad)
                .toList();
    }

    public List<Pelicula> buscarPorGenero(Genero genero) {
        return contenido.stream()
                .filter(pelicula -> pelicula.getGenero().equals(genero))
                .toList();
    }

    public int getDuracionTotal() {
        return contenido.stream().mapToInt(Pelicula::getDuracion).sum();
    }

    public void eliminar(Pelicula pelicula) {
        contenido.remove(pelicula);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Pelicula> getContenido() {
        return contenido;
    }
}
