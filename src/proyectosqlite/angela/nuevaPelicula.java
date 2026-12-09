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
public class nuevaPelicula {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("Título: ");
        String titulo = sc.nextLine().trim();
        
        System.out.print("Año: ");
        int anio = sc.nextInt();
        sc.nextLine();

        System.out.print("¿Vista? (1 = Sí, 0 = No): ");
        int vista = sc.nextInt();
        sc.nextLine();

        System.out.print("Nombre del género: ");
        String nombreGenero = sc.nextLine();

        System.out.print("Nombre del director: ");
        String nombreDirector = sc.nextLine();

        String sqlBuscarGenero = "SELECT id FROM generos WHERE nombre = ?";
        String sqlBuscarDirector = "SELECT id FROM directores WHERE nombre = ?";
        String sqlInsert = "INSERT INTO peliculas (titulo, anio, vista, id_genero, id_director) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conectar.conexionBD(); 
                PreparedStatement psGen = conn.prepareStatement(sqlBuscarGenero); 
                PreparedStatement psDir = conn.prepareStatement(sqlBuscarDirector)) {

            psGen.setString(1, nombreGenero);
            ResultSet rsGen = psGen.executeQuery();

            psDir.setString(1, nombreDirector);
            ResultSet rsDir = psDir.executeQuery();

            if (rsGen.next() && rsDir.next()) {
                int idGenero = rsGen.getInt("id");
                int idDirector = rsDir.getInt("id");

                try (PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {
                    pstmt.setString(1, titulo);
                    pstmt.setInt(2, anio);
                    pstmt.setInt(3, vista);
                    pstmt.setInt(4, idGenero);
                    pstmt.setInt(5, idDirector);
                    pstmt.executeUpdate();
                    System.out.println("Película insertada correctamente.");
                }
            } else {
                System.out.println("No se encontró el género o el director indicado.");
            }
            
            rsGen.close();
            rsDir.close();
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
