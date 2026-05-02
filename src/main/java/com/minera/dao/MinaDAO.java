package com.minera.dao;

import com.minera.model.Mina;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MinaDAO {
    
    public List<Mina> obtenerTodas() {
        List<Mina> minas = new ArrayList<>();
        String sql = "SELECT * FROM minas ORDER BY nombre";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Mina mina = new Mina();
                mina.setId(rs.getInt("id"));
                mina.setNombre(rs.getString("nombre"));
                mina.setUbicacion(rs.getString("ubicacion"));
                mina.setTipoRecurso(rs.getString("tipo_recurso"));
                mina.setFechaApertura(parseFecha(rs.getString("fecha_apertura")));
                mina.setEstado(rs.getString("estado"));
                minas.add(mina);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener minas: " + e.getMessage());
        }
        return minas;
    }

    public void crearMina(Mina mina) {
        String sql = "INSERT INTO minas (nombre, ubicacion, tipo_recurso, fecha_apertura) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, mina.getNombre());
            pstmt.setString(2, mina.getUbicacion());
            pstmt.setString(3, mina.getTipoRecurso());
            pstmt.setString(4, mina.getFechaApertura().toString());
            int filas = pstmt.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Mina creada exitosamente!");
            }
        } catch (SQLException e) {
            System.err.println("Error al crear mina: " + e.getMessage());
        }
    }

    public boolean existeMina(String nombre) {
        String sql = "SELECT COUNT(*) FROM minas WHERE nombre = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar mina: " + e.getMessage());
        }
        return false;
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
