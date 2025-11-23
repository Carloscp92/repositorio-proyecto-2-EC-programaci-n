package biblioteca.simple.app;

import biblioteca.simple.contratos.Prestable;
import biblioteca.simple.modelo.*;
import biblioteca.simple.servicios.Catalogo;
import biblioteca.simple.servicios.PersistenciaUsuarios;



import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static final Catalogo catalogo = new Catalogo();

    private static final List<Usuario> usuarios = new ArrayList<>();

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatos();
        menu();
    }

    private static void cargarDatos() {
        catalogo.altAnadir(new Libro(1, "El Quijote", "1608", Formato.FISICO, "23452452345", "Cervantes"));
        catalogo.altAnadir(new Libro(2, "El nombre del viento", "2007", Formato.FISICO, "234524534534", "Patrick Rothfuss"));
        catalogo.altAnadir(new Pelicula(3, "El Padrino", "1972", Formato.FISICO, "Francis ford copola", 175));
        catalogo.altAnadir(new Pelicula(4, "Parasitos", "2019", Formato.FISICO, "Bong Joon-ho", 132));
        catalogo.altAnadir(new Videojuego(5, "The Witcher 3", "2015", Formato.FISICO, "PC", 18));
        catalogo.altAnadir(new Videojuego(6, "Zelda BOTW", "2017", Formato.FISICO, "Switch", 12));



        usuarios.add(new Usuario(1, "juan"));
        usuarios.add(new Usuario(2, "Maria"));
    }

    private static void menu() {
        int opcion;

        do {
            System.out.println("\n===MENU DE BIBLIOTECA===");
            System.out.println("1.Listar");
            System.out.println("2.Buscar por titulo");
            System.out.println("3.Buscar por año");
            System.out.println("4.Prestar Producto");
            System.out.println("5.Devolver");
            System.out.println("6.Exportar usuarios");
            System.out.println("7.Importar usuarios");
            System.out.println("8. Crear usuario");
            System.out.println("0.Salir");

            while (!sc.hasNextInt()) sc.next();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> listar();
                case 2 -> buscarPorTitulo();
                case 3 -> buscarPorAnio();
                case 4 -> prestar();
                case 5 -> devolver();
                case 6 -> exportarUsuarios();
                case 7 -> importarUsuarios();
                case 8 -> crearUsuario();
                case 0 -> System.out.println("Sayonara");
                default -> System.out.println("Opcion no valida");
            }
        } while (opcion != 0);

    }

    public static void listar() {
        List<Producto> lista = catalogo.Listar();
        if (lista.isEmpty()) {
            System.out.println("Catalogo vacio");
            return;
        }
        System.out.println("==Lista de productos==");

        for (Producto p : lista) System.out.println("-" + p);
    }

    public static void buscarPorTitulo() {
        System.out.println("titulo (escribe parte del titulo");
        String t = sc.nextLine();
        catalogo.buscar(t).forEach(p -> System.out.println("-" + p));
    }

    public static void buscarPorAnio() {
        System.out.println("Año:");
        int a = sc.nextInt();
        sc.nextLine();
        catalogo.buscar(a).forEach(p -> System.out.println("-" + p));
    }

    private static void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados");
            return;
        }
        System.out.println("Lista Usuarios");

        usuarios.forEach(u ->
                System.out.println("-Codigo: " + u.getId() + "| nombre: " + u.getNombre()));
    }

    private static Usuario getUsuarioPorCodigo(int id){
        return usuarios.stream()
                .filter(u -> u.getId()==id)
                .findFirst()
                .orElse(null);
    }

    private static void crearUsuario(){
        System.out.println("Introduce el codigo:");
        int id= sc.nextInt();
        sc.nextLine();
        if (getUsuarioPorCodigo(id) != null){
            System.out.println("Ya existe un usuario con ese codigo");
            return;
        }
        System.out.println("Introduce el nombre:");
        String nombre = sc.nextLine();
        Usuario u = new Usuario(id, nombre);
        usuarios.add(u);
        System.out.println("Usuario creado correctamente");
    }

    public static void prestar() {
        List<Producto> disponibles = catalogo.Listar().stream().filter(p -> p instanceof Prestable pN && !pN.estaPrestado())
                .collect(Collectors.toList());
        if (disponibles.isEmpty()) {
            System.out.println("No hay productos para prestar");
            return;
        }
        System.out.println("Prodcutos disponibles");

        disponibles.forEach(p -> System.out.println("- ID: " + p.getId() + " |" + p));

        System.out.println("Escribe el ID del producto:");
        int id = sc.nextInt();
        sc.nextLine();

        Producto pEncontrado = disponibles.stream()
                .filter(p -> {
                    try {
                        return p.getId() == id;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                })

                .findFirst()
                .orElse(null);

        if (pEncontrado == null) {
            System.out.println("El ID indicado esta prestado");
            return;
        }

        listarUsuarios();

        System.out.println("introduce codigo de usuario");

        int cUsuario = sc.nextInt();
        sc.nextLine();

        Usuario U1 = getUsuarioPorCodigo(cUsuario);
        if (U1 == null){
            System.out.println("Usuario no encontrado. ¿Quieres crearlo?:");
            String entrada = sc.nextLine().trim().toLowerCase();
            if (!entrada.startsWith("s")){
                System.out.println("Operacion cancelada");
                return;
            }
            crearUsuario();
            U1 = getUsuarioPorCodigo(cUsuario);


            if (U1 == null) {
                System.out.println("Error: el usuario no se ha creado correctamente.");
                return;
            }
        }
        Prestable pPrestable = (Prestable) pEncontrado;
        pPrestable.prestar(U1);
        System.out.println("Producto prestado correctamente");
    }

    public static void devolver() {

        List<Producto> pPrestados = catalogo.Listar().stream().filter(p -> p instanceof Prestable pN && pN.estaPrestado())
                .collect(Collectors.toList());
        if (pPrestados.isEmpty()) {
            System.out.println("No hay productos para prestar");
            return;
        }
        System.out.println("Prodcutos prestados");

        pPrestados.forEach(p -> System.out.println("- ID: " + p.getId() + " |" + p));

        System.out.println("Escribe el ID del producto:");
        int id = sc.nextInt();
        sc.nextLine();

        Producto pEncontrado = pPrestados.stream()
                .filter(p -> {
                    try {
                        return p.getId() == id;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                })

                .findFirst()
                .orElse(null);

        if (pEncontrado == null) {
            System.out.println("El ID indicado no existe");
            return;
        }

        Prestable pE = (Prestable) pEncontrado;

        ((Prestable) pEncontrado).devolver();
        System.out.println("Devuelto correctamente");
    }

    private static void exportarUsuarios(){
        try {
            PersistenciaUsuarios.exportar(usuarios);
            System.out.println("Usuarios exportados correctamente");
        } catch (Exception e) {
            System.out.println("Error al exprotar usuarios"+ e.getMessage());
        }
    }

    private static void importarUsuarios(){
        try{
            List<Usuario> cargados = PersistenciaUsuarios.importar();
            usuarios.clear();
            usuarios.addAll(cargados);

            System.out.println("Usuarios cargados con exito");
            
        }catch (Exception e){
            System.out.println("Error al importar:" + e.getMessage());
        }
    }

}