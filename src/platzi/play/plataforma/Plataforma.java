package platzi.play.plataforma;

import platzi.play.contenido.*;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.util.FileUtils;

import java.util.*;

public class Plataforma {
    private final String nombre;
    private final List<Contenido> contenido; // agregacion
    private Map<Contenido, Integer> visualizaciones;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
        this.visualizaciones = new HashMap<>();
    }

    public void agregar(Contenido contenido) {
        Contenido peli = this.buscarPorTitulo(contenido.getTitulo());
        if (peli != null) {
            throw new PeliculaExistenteException(contenido.getTitulo());
        }
        FileUtils.escribirContenido(contenido);
        this.contenido.add(contenido);
    }

    public List<Pelicula> getPeliculas(){
        return contenido.stream()
                .filter(Pelicula.class::isInstance)
                .map(Pelicula.class::cast)
                .toList();
    }

    public List<Documental> getDicumentales(){
        return contenido.stream()
                .filter(Documental.class::isInstance)
                .map(Documental.class::cast)
                .toList();
    }

    public List<Promocionable> getContenidoPromocionable(){
        return contenido.stream()
                .filter(Promocionable.class::isInstance)
                .map(Promocionable.class::cast)
                .toList();
    }

    private int contarVisualizaciones(Contenido contenido){
        int conteo = visualizaciones.getOrDefault(contenido, 0);
        visualizaciones.put(contenido, conteo +1);
        return conteo;
    }

    public void reproducir(Contenido peli) {
        int conteo = this.contarVisualizaciones(peli);
        System.out.println(peli.getTitulo() + " ha sido reproducido " + conteo + " vez(es)");
        peli.reproducir();
    }

    public List<String> getTitulos() {
//        contenido.forEach(pelicula -> System.out.println(pelicula.getTitulo()));
        return contenido.stream()
                .map(Contenido::getTitulo)
                .toList();
    }

    public List<ResumenContenido> getResumenes() {
        return contenido.stream()
                .map(pelicula -> new ResumenContenido(pelicula.getTitulo(),
                        pelicula.getDuracion(),
                        pelicula.getGenero()))
                .toList();
    }


    public Contenido buscarPorTitulo(String titulo) {
        return contenido.stream()
                .filter(pelicula -> pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public List<Contenido> getPopulares(int cantidad) {
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Contenido::getCalificacion).reversed())
                .limit(cantidad)
                .toList();
    }

    public List<Contenido> buscarPorGenero(Genero genero) {
        return contenido.stream()
                .filter(pelicula -> pelicula.getGenero().equals(genero))
                .toList();
    }

    public int getDuracionTotal() {
        return contenido.stream().mapToInt(Contenido::getDuracion).sum();
    }

    public void eliminar(Contenido contenido) {
        this.contenido.remove(contenido);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Contenido> getContenido() {
        return contenido;
    }
}
