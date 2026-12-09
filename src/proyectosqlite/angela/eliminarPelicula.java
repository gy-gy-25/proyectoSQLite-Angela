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
public class eliminarPelicula {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("ID de la película a borrar: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sqlBuscar = "SELECT id, titulo, anio FROM peliculas WHERE id = ?";
        String sqlBorrar = "DELETE FROM peliculas WHERE id = ?";

        try (Connection conn = conectar.conexionBD(); PreparedStatement psBuscar = conn.prepareStatement(sqlBuscar)) {

            psBuscar.setInt(1, id);
            ResultSet rs = psBuscar.executeQuery();

            if (rs.next()) {
                System.out.println("Película encontrada: " + rs.getInt("id") + " | "
                        + rs.getString("titulo") + " (" + rs.getInt("anio") + ")");

                System.out.print("¿Seguro que quieres borrar la película? (s/n): ");
                String respuesta = sc.nextLine().trim().toLowerCase();

                if (respuesta.equals("s")) {
                    try (PreparedStatement pstmt = conn.prepareStatement(sqlBorrar)) {
                        pstmt.setInt(1, id);
                        int filas = pstmt.executeUpdate();

                        if (filas > 0) {
                            System.out.println("Película borrada correctamente.");
                        } else {
                            System.out.println("No se encontró la película con ID " + id);
                        }
                    }
                } else {
                    System.out.println("Borrado cancelado.");
                }
            } else {
                System.out.println("No se encontró la película con ID " + id);
            }

            rs.close();
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
