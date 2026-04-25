package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.Conexion;

public class crudCamiones {

    // REGISTRAR CAMIÓN
    public boolean registrarCamion(String patente, String marca, String modelo, 
                                   int anio, float capacidad, int km, String fechaMantencion, String estado) {

        String sql = "INSERT INTO camiones (patente, marca, modelo, anio, km, capacidad_carga, fecha_ultima_mantencion, estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = new Conexion().establecerConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patente);
            ps.setString(2, marca);
            ps.setString(3, modelo);
            ps.setInt(4, anio);
            ps.setInt(5, km);
            ps.setFloat(6, capacidad);
            ps.setString(7, fechaMantencion);
            ps.setString(8, estado);

            ps.executeUpdate();
            con.close();

            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar camión: " + e.getMessage());
            return false;
        }
    }

    public ResultSet buscarCamion(String patente) {

        String sql = "SELECT * FROM camiones WHERE patente = ?";

        try {
            Connection con = new Conexion().establecerConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patente);

            return ps.executeQuery();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
            return null;
        }
    }
    
    public boolean actualizarKilometraje(String patente, int nuevoKm) {
        String sql = "UPDATE camiones SET km = ? WHERE patente = ?";
        
        try {
            Connection con = new Conexion().establecerConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setInt(1, nuevoKm);
            ps.setString(2, patente);
            
            ps.executeUpdate();
            con.close();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar km: " + e.getMessage());
            return false;
        }
    }
}