package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import model.Vehiculo;

public class VehiculoDAO {

    private static final String INSERTAR = "INSERT INTO vehiculos (matricula, marca, modelo, anio, combustible, kilometraje, estado, fecha_revision, conductor) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";


    // metodo para insertar un vehiculo en la base de datos usando JDBC y PreparedStatement
    public void insertar(Vehiculo v) {
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(INSERTAR)) {
            ps.setString(1, v.getMatricula());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setString(5, v.getCombustible());
            ps.setInt(6, v.getKilometraje());
            ps.setString(7, v.getEstado());
            ps.setString(8, v.getFechaRevision());
            ps.setString(9, v.getConductor());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Vehiculo> listar() {

        // Implementar el método para listar los vehículos desde la base de datos
        List<Vehiculo> vehiculos = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                v.setMatricula(rs.getString("matricula"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setAnio(rs.getInt("anio"));
                v.setCombustible(rs.getString("combustible"));
                v.setKilometraje(rs.getInt("kilometraje"));
                v.setEstado(rs.getString("estado"));
                v.setFechaRevision(rs.getString("fecha_revision"));
                v.setConductor(rs.getString("conductor"));
                vehiculos.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return vehiculos;
    }


public void eliminar(String matricula) {
    // metodo que elimina un vehiculo de la base de datos por matricula usando preparedstatement
    String sql = "DELETE FROM vehiculos WHERE matricula = ?";
    try (Connection conn = Conexion.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, matricula);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();

}

}


public Vehiculo obtenerPorMatricula(String matricula) {
    Vehiculo v = null;
    String sql = "SELECT * FROM vehiculos WHERE matricula = ?";
    try (Connection conn = Conexion.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, matricula);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                v = new Vehiculo();
                v.setMatricula(rs.getString("matricula"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setAnio(rs.getInt("anio"));
                v.setCombustible(rs.getString("combustible"));
                v.setKilometraje(rs.getInt("kilometraje"));
                v.setEstado(rs.getString("estado"));
                v.setFechaRevision(rs.getString("fecha_revision"));
                v.setConductor(rs.getString("conductor"));
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return v;
}



public void actualizar(Vehiculo v) {
     // metodo para updatar un vehiculo en la base de datos usando JDBC y PreparedStatement
    String sql = "UPDATE vehiculos SET marca = ?, modelo = ?, anio = ?, combustible = ?, kilometraje = ?, estado = ?, fecha_revision = ?, conductor = ? WHERE matricula = ?";
    try (Connection conn = Conexion.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, v.getMarca());
        ps.setString(2, v.getModelo());
        ps.setInt(3, v.getAnio());
        ps.setString(4, v.getCombustible());
        ps.setInt(5, v.getKilometraje());
        ps.setString(6, v.getEstado());
        ps.setString(7, v.getFechaRevision());
        ps.setString(8, v.getConductor());
        ps.setString(9, v.getMatricula());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
