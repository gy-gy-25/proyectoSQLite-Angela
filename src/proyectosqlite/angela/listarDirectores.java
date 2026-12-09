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
 * @author Angela's-PC
 */
public class listarDirectores {

    public static void ejecutar() {
        String sql = "SELECT * FROM directores ORDER BY id";

        try (Connection conn = conectar.conexionBD(); 
                Statement stmt = conn.createStatement(); 
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\nLista de directores");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("nombre")
                        + " (" + rs.getString("nacionalidad") + ")");
            }
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }
}
