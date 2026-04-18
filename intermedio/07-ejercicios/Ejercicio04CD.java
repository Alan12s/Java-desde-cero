class CD {
    private String titulo;
    private String artista;
    private int anio;
    private int duracion;
    
    public CD(String titulo, String artista, int anio, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.anio = anio;
        this.duracion = duracion;
    }
    
    public boolean esAntiguo() {
        return anio < 2000;
    }
    
    public void mostrar() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Anio: " + anio);
        System.out.println("Antiguo: " + esAntiguo());
    }
}

public class Ejercicio04CD {
    public static void main(String[] args) {
        CD cd = new CD("Thriller", "Michael Jackson", 1982, 42);
        cd.mostrar();
    }
}