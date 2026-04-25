package model;

import java.sql.Connection; //permite trabajar con conexion DB
import java.sql.DriverManager; // administra los drivers JDBC
import java.sql.SQLException; // Maneja los errores

public class Conexion {

    private String baseDatos = "Hirata";
    private String usuario = "root";
    private String clave = "";
    private String url = "jdbc:mysql://localhost:3306/" + baseDatos;
    
    private Connection conexion = null;
    public Connection establecerConexion(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url,usuario,clave);
            System.out.println("conectado exitosamente");
        } catch (ClassNotFoundException error) {
            System.out.println("Driver no encontrado "+ error);
        } catch (SQLException OtroError){
            System.out.println("Error al conectar "+ OtroError );
        }
        return conexion;
    }

    public void cerrar(){
        try {
            if (conexion != null && !conexion.isClosed()){
                conexion.close();
                System.out.println("Conexion cerrada exitosamente");
            }
        } catch (SQLException e) {
            System.out.println("Error al desconectar: "+ e);
        }
    }
}