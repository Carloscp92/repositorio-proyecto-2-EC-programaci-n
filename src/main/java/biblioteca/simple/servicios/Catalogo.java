package biblioteca.simple.servicios;

import biblioteca.simple.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private final List<Producto> productos = new ArrayList<>();



    public void altAnadir(Producto p){
        productos.add(p);
    }

    public List<Producto> Listar() {return new ArrayList<>(productos);
    }

    public List<Producto> buscar (String titulo){

        List<Producto> resultados = new ArrayList<>();

        for (Producto p: productos){
            if(p.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                resultados.add(p);
        }
        return resultados;
    }

    public List<Producto> buscar (int anio){

        List<Producto> resultados = new ArrayList<>();

        for (Producto p: productos){
            if(Integer.parseInt(p.getanio()) == anio)
                resultados.add(p);
        }
        return resultados;
    }
}
