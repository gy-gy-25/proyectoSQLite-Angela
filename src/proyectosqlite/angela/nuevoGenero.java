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
public class nuevoGenero {

    public static void ejecutar(Scanner sc) {
        sc.nextLine();
        System.out.print("Nombre del género: ");
        String nombre = sc.nextLine();

        String sql = "INSERT INTO generos (nombre) VALUES (?)";

        try (Connection conn = conectar.conexionBD(); 
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            pstmt.executeUpdate();
            System.out.println("Género insertado correctamente.");
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
