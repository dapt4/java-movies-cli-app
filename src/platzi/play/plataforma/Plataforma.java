package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;
import platzi.play.contenido.Genero;
import platzi.play.excepcion.PeliculaExistenteException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Plataforma {
    private final String nombre;
    private final List<Pelicula> contenido; // agregacion

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
    }

    public void agregar(Pelicula pelicula) {
        Pelicula peli = this.buscarPorTitulo(pelicula.getTitulo());
        if (peli != null){
            throw new PeliculaExistenteException(pelicula.getTitulo());
        }
        contenido.add(pelicula);
    }

    public List<String> getTitulos() {
//        contenido.forEach(pelicula -> System.out.println(pelicula.getTitulo()));
        return contenido.stream()
                .map(Pelicula::getTitulo)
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
