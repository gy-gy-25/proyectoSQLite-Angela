/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectosqlite.angela;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Angela Jimenez Rubio
 */
public class listarPeliculas {

    public static void ejecutar() throws ClassNotFoundException {

        String sql = "SELECT p.id, p.titulo, p.anio, p.vista, g.nombre AS genero, d.nombre AS director "
                + "FROM peliculas p "
                + "JOIN generos g ON p.id_genero = g.id "
                + "JOIN directores d ON p.id_director = d.id "
                + "ORDER BY p.id";

        try (Connection conn = conectar.conexionBD(); 
                Statement stmt = conn.createStatement(); 
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\nLista de películas: ");
            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                int anio = rs.getInt("anio");
                String genero = rs.getString("genero");
                String director = rs.getString("director");
                String vista = (rs.getInt("vista") == 1) ? "Sí" : "No";

                System.out.println(id + " | " + titulo + " (" + anio + ") | "
                        + genero + " | " + director + " | Vista: " + vista);
            }
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
