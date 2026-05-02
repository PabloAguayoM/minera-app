package com.minera.model;

import java.time.LocalDate;
import java.util.List;

public class Mina {
    private int id;
    private String nombre;
    private String ubicacion;
    private String tipoRecurso;
    private LocalDate fechaApertura;
    private String estado;
    
    public Mina() {}

    public Mina(String nombre, String ubicacion, String tipoRecurso, LocalDate fechaApertura) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.tipoRecurso = tipoRecurso;
        this.fechaApertura = fechaApertura;
        this.estado = "ACTIVA";
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public String getTipoRecurso() { return tipoRecurso; }
    public void setTipoRecurso(String tipoRecurso) { this.tipoRecurso = tipoRecurso; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate fechaApertura) { this.fechaApertura = fechaApertura; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format("[ID:%-3d] %-20s | %-15s | %-8s | Estado: %s", 
                id, nombre, ubicacion, tipoRecurso, estado);
    }
}
