package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBDD {
    // 1. Configuración (Ajusta con tus datos de MySQL desde el workbech)
    private static final String URL = "jdbc:mysql://localhost:3306/delivery_app";
    private static final String USER = "root";
    private static final String PASS = "clientmod23"; 

    // 2. Método para conectar
    public static Connection getConexion() {
        try { // iniciar sentencia para el manejo de errores
            // Carga dinámicamente la clase del controlador (Driver) JDBC de MySQL en la memoria de la aplicación.
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Solicita al DriverManager de Java que establezca una conexión activa con la base de datos.
            // getConnection(): Intenta establecer la conexión utilizando tres variables
            return DriverManager.getConnection(URL, USER, PASS);
            //  cath define un bloque de código para manejar una excepción (un error)
            // // Ocurre si la  falla. Esto significa que el Driver
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de Conexión: " + e.getMessage());
            return null;
        }
    }
    // mensajes para indicar la conexion establecida o no establecida (prueba)
    public static void main(String[] args) {
        Connection prueba = getConexion();
        if (prueba != null) {
            System.out.println("¡CONEXIÓN EXITOSA! ");
        } else {
            System.out.println("FALLÓ LA CONEXIÓN ");
        }
    }
}