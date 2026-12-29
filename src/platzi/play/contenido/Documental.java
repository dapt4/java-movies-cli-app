package platzi.play.contenido;

public class Documental extends Contenido implements Promocionable {
    private String narrador;

    public Documental(String titulo, int duracion, Genero genero, double calificacion, String narrador) {
        super(titulo, duracion, genero, calificacion);
        this.narrador = narrador;
    }

    public Documental(String titulo, int duracion, Genero genero, String narrador) {
        super(titulo, duracion, genero);
        this.narrador = narrador;
    }

    public Documental() {
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo el documental " + getTitulo() + " narrado por: " + getNarrador());
    }

    @Override
    public String promocionar() {
        return "Descubre el contenido promocional: " + getTitulo() + " narrado por: " + getNarrador() + " ahora  en platzi play";
    }

    public String getNarrador() {
        return narrador;
    }
}
