package com.minera.dao;

import com.minera.model.Equipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {
    
    public List<Equipo> obtenerTodos() {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT * FROM equipos ORDER BY nombre";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Equipo equipo = new Equipo();
                equipo.setId(rs.getInt("id"));
                equipo.setNombre(rs.getString("nombre"));
                equipo.setTipo(rs.getString("tipo"));
                equipo.setMinaId(rs.getInt("mina_id"));
                equipo.setEstado(rs.getString("estado"));

                equipo.setFechaAdquisicion(parseFecha(rs.getString("fecha_adquisicion")));

                equipos.add(equipo);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener equipos: " + e.getMessage());
        }
        return equipos;
    }

    public void crearEquipo(Equipo equipo) {
        String sql = "INSERT INTO equipos (nombre, tipo, mina_id, estado, fecha_adquisicion) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, equipo.getNombre());
            pstmt.setString(2, equipo.getTipo());
            pstmt.setInt(3, equipo.getMinaId());
            pstmt.setString(4, equipo.getEstado());
            pstmt.setString(5, equipo.getFechaAdquisicion().toString());
            
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Equipo creado exitosamente!");
            }
        } catch (SQLException e) {
            System.err.println("Error al crear equipo: " + e.getMessage());
        }
    }

    private LocalDate parseFecha(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }

        try {
            return LocalDate.parse(valor);
        } catch (Exception e) {
            return null;
        }
    }
}
