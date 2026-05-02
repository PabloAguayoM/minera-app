package com.minera.dao;

import com.minera.model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    
    public List<Empleado> obtenerTodos() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleados ORDER BY nombre";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setId(rs.getInt("id"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setCedula(rs.getString("cedula"));
                empleado.setCargo(rs.getString("cargo"));
                empleado.setMinaId(rs.getInt("mina_id"));
                empleado.setSalario(rs.getDouble("salario"));

                empleado.setFechaContratacion(parseFecha(rs.getString("fecha_contratacion")));

                empleados.add(empleado);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener empleados: " + e.getMessage());
        }
        return empleados;
    }

    public void crearEmpleado(Empleado empleado) {
        String sql = "INSERT INTO empleados (nombre, cedula, cargo, mina_id, salario, fecha_contratacion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, empleado.getCedula());
            pstmt.setString(3, empleado.getCargo());
            pstmt.setInt(4, empleado.getMinaId());
            pstmt.setDouble(5, empleado.getSalario());
            pstmt.setString(6, empleado.getFechaContratacion().toString());
            
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Empleado creado exitosamente!");
            }
        } catch (SQLException e) {
            System.err.println("Error al crear empleado: " + e.getMessage());
        }
    }

    public boolean existeCedula(String cedula) {
        String sql = "SELECT COUNT(*) FROM empleados WHERE cedula = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cedula);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar cedula: " + e.getMessage());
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
