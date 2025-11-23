package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Libro extends Producto implements Prestable {

    private String autor;
    private String isbn;
    private boolean prestado;
    private Usuario prestadoA;


    public Libro(int id, String titulo, String anio, Formato formato, String autor, String isbn) {
        super(id, titulo, anio, formato);
        this.autor = autor;
        this.isbn = isbn;
    }

    public Libro(String titulo, String anio, Formato formato, String autor, String isbn) {
        super(titulo, anio, formato);
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override public void prestar(Usuario u){
        if (prestado) throw new IllegalStateException("Ya esta prestado");
        this.prestado=true;
        this.prestadoA = u;
    }



    @Override public void devolver(){
        this.prestado=false;
        this.prestadoA = null;
    }

    @Override public boolean estaPrestado(){return this.prestado;}

    @Override
    public String toString() {
        return "Libro{" +
                "autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", id=" + id +
                ", titulo='" + titulo + '\'' +
                ", anio='" + anio + '\'' +
                ", formato=" + formato +
                '}';
    }
}
