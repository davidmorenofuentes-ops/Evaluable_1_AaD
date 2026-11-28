package BD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectorBD {

    private static Connection conexion;

    public static Connection getConexion() {
            if (conexion == null) {
                crearNuevConexion();
            }
        return conexion;
    }

    private static void crearNuevConexion() {
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://localhost/Almacen_EV","root","");
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
        }
    }
}
