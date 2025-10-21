package SQL.Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class conexion {
    public static Connection getConexion() {
        
        String url = "jdbc:sqlserver://DESKTOP-0S4N9NF:1433;"
           + "databaseName=CRUD;"
           + "encrypt=false;"
           + "trustServerCertificate=true;"
           + "integratedSecurity=true;";

try {
    Connection con = DriverManager.getConnection(url);
    System.out.println("Conexión exitosa con autenticación de Windows.");
    return con;
} catch (SQLException ex) {
    System.out.println("Error de conexión: " + ex.getMessage());
    return null;
}
    }

    public static PreparedStatement prepareStatement(String sql) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}