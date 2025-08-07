package mx.edu.utez.logica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    // Método reutilizable para obtener conexión
    public static Connection obtenerConexion() throws SQLException {
        String ubicacionWallet = "C:\\Users\\CC6\\Desktop\\MOSTRAR\\src\\main\\resources\\Wallet_GWEKVNTDH8K1YKMU";
        System.setProperty("oracle.net.tns_admin", ubicacionWallet);
        String jdbcurl = "jdbc:oracle:thin:@gwekvntdh8k1ykmu_high";
        String userName = "ADMIN";
        String password = "Cafeina_PM02";

        return DriverManager.getConnection(jdbcurl, userName, password);
    }

    // Método de prueba para verificar conexión y mostrar datos de una tabla
    public static void main(String[] args) {
        try {
            // Carga el driver de Oracle (opcional desde Java 6+ si usas JDBC 4.0+)
            Class.forName("oracle.jdbc.OracleDriver");

            // Establece la conexión usando el método obtenerConexion()
            Connection con = obtenerConexion();
            System.out.println("Conexión establecida correctamente.");

            // Crea y ejecuta una consulta de prueba
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM AUTOR"); // Cambia "AUTOR" por tu tabla real

            // Imprime los resultados
            while (rs.next()) {
                System.out.println(rs.getString(1)); // Imprime la primera columna
            }

            // Cierra recursos
            rs.close();
            stmt.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el driver JDBC de Oracle.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al conectar o consultar la base de datos.");
            e.printStackTrace();
        }
    }
}
