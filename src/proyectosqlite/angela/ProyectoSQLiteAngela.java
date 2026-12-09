/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosqlite.angela;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

/**
 *
 * @author Angela's-PC
 */
public class ProyectoSQLiteAngela {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n ---- MENÚ DE GESTIÓN DE PELÍCULAS ---- ");
            System.out.println("1 --- Listar películas existentes ");
            System.out.println("2 --- Añadir nueva película ");
            System.out.println("3 --- Modificar película ");
            System.out.println("4 --- Eliminar película ");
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
                case 0 ->
                    System.out.println("Ten un buen día. ¡Hasta pronto!");
                default ->
                    System.out.println("Opción incorrecta. Introduzca un número válido, por favor. ");
            }

        } while (opcion != 0);

        sc.close();
    }
}
