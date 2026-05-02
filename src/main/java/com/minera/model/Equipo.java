package com.minera.model;

import java.time.LocalDate;

public class Equipo {
    private int id;
    private String nombre;
    private String tipo;
    private int minaId;
    private String estado;
    private LocalDate fechaAdquisicion;

    public Equipo() {}

    public Equipo(String nombre, String tipo, int minaId, LocalDate fechaAdquisicion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.minaId = minaId;
        this.estado = "OPERATIVO";
        this.fechaAdquisicion = fechaAdquisicion;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getMinaId() { return minaId; }
    public void setMinaId(int minaId) { this.minaId = minaId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFechaAdquisicion() { return fechaAdquisicion; }
    public void setFechaAdquisicion(LocalDate fechaAdquisicion) { this.fechaAdquisicion = fechaAdquisicion; }

    @Override
    public String toString() {
        return String.format("[ID:%-3d] %-20s | %-12s | Mina:%-2d | Estado: %s", 
                id, nombre, tipo, minaId, estado);
    }
}
