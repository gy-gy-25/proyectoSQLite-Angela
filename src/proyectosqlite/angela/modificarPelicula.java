/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectosqlite.angela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 *
 * @author Angela Jimenez Rubio
 */
public class modificarPelicula {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("ID de la película a modificar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo título: ");
        String titulo = sc.nextLine();

        System.out.print("Nuevo año: ");
        int anio = sc.nextInt();
        sc.nextLine();

        System.out.print("¿Vista? (1 = Sí, 0 = No): ");
        int vista = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo género: ");
        String nombreGenero = sc.nextLine();

        System.out.print("Nuevo director: ");
        String nombreDirector = sc.nextLine();

        String sqlBuscarGenero = "SELECT id FROM generos WHERE nombre = ?";
        String sqlBuscarDirector = "SELECT id FROM directores WHERE nombre = ?";
        String sqlUpdate = "UPDATE peliculas SET titulo = ?, anio = ?, vista = ?, id_genero = ?, id_director = ? WHERE id = ?";

        try (Connection conn = conectar.conexionBD(); 
                PreparedStatement psGen = conn.prepareStatement(sqlBuscarGenero); 
                PreparedStatement psDir = conn.prepareStatement(sqlBuscarDirector)) {

            psGen.setString(1, nombreGenero);
            ResultSet rsGen = psGen.executeQuery();

            psDir.setString(1, nombreDirector);
            ResultSet rsDir = psDir.executeQuery();

            if (!rsGen.next() || !rsDir.next()) {
                System.out.println("No se encontró el género o el director indicado.");
                rsGen.close();
                rsDir.close();
                return;
            }

            int idGenero = rsGen.getInt("id");
            int idDirector = rsDir.getInt("id");
            rsGen.close();
            rsDir.close();

            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
                pstmt.setString(1, titulo);
                pstmt.setInt(2, anio);
                pstmt.setInt(3, vista);
                pstmt.setInt(4, idGenero);
                pstmt.setInt(5, idDirector);
                pstmt.setInt(6, id);

                int filas = pstmt.executeUpdate();
                if (filas > 0) {
                    System.out.println("Película modificada correctamente.");
                } else {
                    System.out.println("No se encontró la película con ID " + id);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
