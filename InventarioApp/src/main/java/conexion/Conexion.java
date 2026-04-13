package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/inventario?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "1234"; // 👈 CAMBIA por tu contraseña real

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return con;
    }
}
