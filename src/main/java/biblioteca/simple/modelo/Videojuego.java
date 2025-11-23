package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Videojuego extends Producto implements Prestable {


    private String plataforma;
    private int edadMinima;
    private boolean prestado;
    private Usuario prestadoA;

    public Videojuego (int id, String titulo, String anio, Formato formato, String plataforma, int edadMinima){
        super(id,titulo,anio,formato);
        this.plataforma = plataforma;
        this.edadMinima = edadMinima;

        this.prestado = false;
        this.prestadoA = null;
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

    @Override public boolean estaPrestado (){return this.prestado;}

    @Override
    public String toString() {
        return "Videojuego{" +
                "plataforma=" + plataforma + '\'' +
                ", edad minima=" + edadMinima + '\'' +
                ", id=" + id +
                ", titulo=" + titulo + '\'' +
                ", anio=" + anio + '\'' +
                ", formato=" + formato +
                '}';
    }

}
