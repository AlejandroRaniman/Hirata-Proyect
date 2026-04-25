package Clases;

import model.Conexion;
import view.frmLogin;

public class Principal {

    public static void main(String[] args) {
        // 1. Mantenemos tu comprobación de base de datos original
        Conexion conexion1 = new Conexion();
        if(conexion1.establecerConexion() != null){
            System.out.println("Conexión exitosa. Iniciando sistema...");
            conexion1.cerrar();
        }

        // 2. Ejecutamos la ventana de Login
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmLogin().setVisible(true);
            }
        });
    }
}