package com.minera.model;

import java.time.LocalDate;

public class Empleado {
    private int id;
    private String nombre;
    private String cedula;
    private String cargo;
    private int minaId;
    private double salario;
    private LocalDate fechaContratacion;

    public Empleado() {}

    public Empleado(String nombre, String cedula, String cargo, int minaId, double salario) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cargo = cargo;
        this.minaId = minaId;
        this.salario = salario;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public int getMinaId() { return minaId; }
    public void setMinaId(int minaId) { this.minaId = minaId; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    @Override
    public String toString() {
        return String.format("[ID:%-3d] %-20s | %-12s | Salario: $%,.0f", id, nombre, cargo, salario);
    }
}
