/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectosqlite.angela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

/**
 *
 * @author Angela's-PC
 */
public class nuevoDirector {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("Nombre del director: ");
        String nombre = sc.nextLine();

        System.out.print("Nacionalidad: ");
        String nacionalidad = sc.nextLine();

        String sql = "INSERT INTO directores (nombre, nacionalidad) VALUES (?, ?)";

        try (Connection conn = conectar.conexionBD(); 
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            pstmt.setString(2, nacionalidad);
            pstmt.executeUpdate();
            System.out.println("Director insertado correctamente.");
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
