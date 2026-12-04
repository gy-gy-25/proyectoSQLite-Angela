/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosqlite.angela;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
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
        int opcion = -1;
        do {
            System.out.println("-----MENU------");
            System.out.println("1...Listar Jugadores");
            System.out.println("2...Nuevo Jugador");
            System.out.println("3...Modificar Jugador");
            System.out.println("4...Eliminar Jugador");
            System.out.println("0...SALIR");
            System.out.println("Dime opcion: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 ->
                    Listar();
                case 2 ->
                    Nuevo(sc);
                case 3 ->
                    Modificar(sc);
                case 4 ->
                    Eliminar(sc);
                case 0 ->
                    System.out.println("Hasta luego!!!!");
                default ->
                    System.out.println("Opcion incorrecta!!!");
            }

        } while (opcion != 0);

        sc.close();
    }

    private static Connection conectar() throws SQLException {
        String url = "jdbc:sqlite:ligalite.db";
        return DriverManager.getConnection(url);
    }

    private static void Listar() {
        try {

            // Establecer la conexión con la BD
            Connection c = conectar();

            // Preparar la consulta
            Statement sentencia = c.createStatement();
            ResultSet respuesta = sentencia.executeQuery("SELECT * FROM Jugadores");

            // Recorremos la respuesta para visualizar cada fila
            while (respuesta.next()) {
                System.out.println(respuesta.getString("codigo") + " " + respuesta.getString("nombre") + " " + respuesta.getString("fecha") + " "
                        + respuesta.getString("posicion") + " " + respuesta.getString("cod_equipo"));
            }

            respuesta.close();
            sentencia.close();
            c.close();

        } catch (SQLException sqlE) {
            System.err.println("\nHubo problemas con la base de datos:");
            System.err.println("Mensaje:\t" + sqlE.getMessage());
            System.err.println("Estado SQL:\t" + sqlE.getSQLState());
            System.err.println("Codigo Error:\t" + sqlE.getErrorCode());
        }
    }

    private static void Nuevo(Scanner sc) {
        String codigo, nombre, posicion, cod_equipo, fecha;
        Connection c;
        PreparedStatement ps;
        sc.nextLine();

        System.out.println("Introduce un código del jugador: ");
        codigo = sc.nextLine();
        System.out.println("Introduce un nombre del jugador: ");
        nombre = sc.nextLine();
        System.out.println("Introduce una posición del jugador: ");
        posicion = sc.nextLine();
        System.out.println("Introduce una fecha de alta del jugador: ");
        fecha = sc.nextLine();
        System.out.println("Introduce un código del equipo del jugador: ");
        cod_equipo = sc.nextLine();

        try {

            // Establecer la conexión con la BD
            c = conectar();
            ps = c.prepareStatement("INSERT INTO jugadores (codigo,nombre,fecha,posicion,cod_equipo) VALUES (?,?,?,?,?)");
            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, fecha);
            ps.setString(4, posicion);
            ps.setString(5, cod_equipo);
            ps.executeUpdate();
            System.out.println("Insertado correctamente");
            ps.close();
            c.close();

        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

    private static void Modificar(Scanner sc) {
        String cod, nom, pos, cod_equi, fech;  // nuevos datos
        sc.nextLine();

        System.out.println("Introduce el codigo del jugador a modificar: ");
        String codJ = sc.nextLine();

        try {
            Connection c = conectar();
            PreparedStatement ps = c.prepareStatement("SELECT * FROM jugadores WHERE codigo = ?");
            ps.setString(1, codJ);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getString("codigo") + " | " + rs.getString("nombre") + " | " + rs.getString("fecha") + " | "
                        + rs.getString("posicion") + " | " + rs.getString("cod_equipo"));
                char respu;
                System.out.println("¿Estás seguro? (s/n): ");
                respu = sc.next().toLowerCase().charAt(0);

                if (respu == 's') {
                    sc.nextLine();
                    System.out.println("Dime nuevo codigo del jugador: ");
                    cod = sc.nextLine();
                    System.out.println("Dime nuevo nombre del jugador: ");
                    nom = sc.nextLine();
                    System.out.println("Dime nueva posición del jugador: ");
                    pos = sc.nextLine();
                    System.out.println("Dime nuevo codigo del equipo del jugador: ");
                    cod_equi = sc.nextLine();
                    System.out.println("Dime nueva fecha de jugador: ");
                    fech = sc.nextLine();

                    PreparedStatement psActualizar = c.prepareStatement(
                            "UPDATE jugadores SET codigo = ?, nombre = ?, fecha = ?, posicion = ?, cod_equipo = ? WHERE codigo = ?"
                    );
                    psActualizar.setString(1, cod);
                    psActualizar.setString(2, nom);
                    psActualizar.setString(3, fech);
                    psActualizar.setString(4, pos);
                    psActualizar.setString(5, cod_equi);
                    psActualizar.setString(6, codJ);

                    int filasAfectadas = psActualizar.executeUpdate();
                    if (filasAfectadas > 0) {
                        System.out.println("Jugador actualizado correctamente");
                    }

                    psActualizar.close();
                }
            } else {
                System.out.println("No hay ningun jugador con ese código");
            }
            
            rs.close();
            ps.close();
            c.close();

        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

    private static void Eliminar(Scanner sc) {
        sc.nextLine(); // limpiar buffer
        System.out.println("Dime codigo del jugador a eliminar:");
        String codJ = sc.nextLine();
        String sqlSelect = "SELECT * FROM jugadores WHERE codigo = ?";
        String sqlDelete = "DELETE FROM jugadores WHERE codigo = ?";

        try {

            Connection conn = conectar();
            PreparedStatement ps = conn.prepareStatement(sqlSelect);
            ps.setString(1, codJ);
            boolean existe = false;

            // 1. Leemos los datos y cerramos el ResultSet al salir de este bloque try
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    existe = true;
                    System.out.println(rs.getString("codigo") + " " + rs.getString("nombre") + " "
                            + rs.getString("fecha") + " " + rs.getString("posicion") + " "
                            + rs.getString("cod_equipo"));
                }
            } //Aquí se cierra y libera el bloqueo de lectura en SQLite

            if (existe) {
                System.out.println("¿Estas seguro (s/n)?");
                char respu = sc.next().toLowerCase().charAt(0);

                if (respu == 's') {
                    try (PreparedStatement psEliminar = conn.prepareStatement(sqlDelete)) {
                        psEliminar.setString(1, codJ);
                        psEliminar.executeUpdate();
                        System.out.println("Jugador borrado correctamente");
                    }
                }
            } else {
                System.out.println("Ese jugador no existe");
            }
            
            ps.close();
            conn.close();

        } catch (SQLException ex) {
            System.out.println("\nHubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

}
