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
 * @author Angela's-PC
 */
public class listarPeliculasXGenero {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("Introduce el género: ");
        String nombreGenero = sc.nextLine().trim();

        String sql = "SELECT p.id, p.titulo, p.anio, d.nombre AS director "
                + "FROM peliculas p "
                + "JOIN generos g ON p.id_genero = g.id "
                + "JOIN directores d ON p.id_director = d.id "
                + "WHERE LOWER(g.nombre) = LOWER(?) "
                + "ORDER BY p.id";

        try (Connection conn = conectar.conexionBD(); 
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombreGenero);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\nPelículas de " + nombreGenero + ": ");
            boolean hayPeliculas = false;

            while (rs.next()) {
                hayPeliculas = true;
                System.out.println(rs.getInt("id") + " | " + rs.getString("titulo")
                        + " (" + rs.getInt("anio") + ") | " + rs.getString("director"));
            }

            if (!hayPeliculas) {
                System.out.println("No hay películas registradas para ese género.");
            }
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
