/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosqlite.angela;

import java.util.Scanner;

/**
 *
 * @author Angela's-PC
 */
public class ProyectoSQLiteAngela {

    /**
     * @param args the command line arguments
     * @throws java.lang.ClassNotFoundException
     */
    public static void main(String[] args) throws ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n ---- MENÚ DE GESTIÓN DE PELÍCULAS ---- ");
            System.out.println("1 --- Listar películas existentes ");
            System.out.println("2 --- Añadir nueva película ");
            System.out.println("3 --- Modificar película ");
            System.out.println("4 --- Eliminar película ");
            System.out.println("5 --- Listar géneros");
            System.out.println("6 --- Nuevo género");
            System.out.println("7 --- Listar directores");
            System.out.println("8 --- Nuevo director");
            System.out.println("9 --- Listar películas por género");
            System.out.println("0 --- SALIR DEL MENÚ");
            System.out.println("Seleccione una opción del menú: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 ->
                    listarPeliculas.ejecutar();
                case 2 ->
                    nuevaPelicula.ejecutar(sc);
                case 3 ->
                    modificarPelicula.ejecutar(sc);
                case 4 ->
                    eliminarPelicula.ejecutar(sc);
                case 5 ->
                    listarGeneros.ejecutar();
                case 6 ->
                    nuevoGenero.ejecutar(sc);
                case 7 ->
                    listarDirectores.ejecutar();
                case 8 ->
                    nuevoDirector.ejecutar(sc);
                case 9 ->
                    listarPeliculasXGenero.ejecutar(sc);
                case 0 ->
                    System.out.println("Ten un buen día. ¡Hasta pronto!");
                default ->
                    System.out.println("Opción incorrecta. Introduzca un número válido, por favor. ");
            }

        } while (opcion != 0);

        sc.close();
    }
}
