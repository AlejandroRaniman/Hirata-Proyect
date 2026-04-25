package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.Conexion;

public class crudUsuarios {

    // REGISTRAR USUARIO
    public boolean registrarUsuario(String nombre, String apellido, String rut,
                                    String telefono, String email, String contrasena) {

        String sql = "INSERT INTO usuarios (nombre, apellido, rut, telefono, email, contrasena) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = new Conexion().establecerConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, rut);
            ps.setString(4, telefono);
            ps.setString(5, email);
            ps.setString(6, contrasena);

            ps.executeUpdate();
            con.close();

            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage());
            return false;
        }
    }

    // LOGIN
    public ResultSet login(String usuario, String contrasena) {

        String sql = "SELECT * FROM usuarios WHERE email = ? AND contrasena = ?";

        try {
            Connection con = new Conexion().establecerConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            return ps.executeQuery();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error login: " + e.getMessage());
            return null;
        }
    }
}