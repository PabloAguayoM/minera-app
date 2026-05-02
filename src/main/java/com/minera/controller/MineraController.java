package com.minera.controller;

import com.minera.dao.EmpleadoDAO;
import com.minera.dao.EquipoDAO;
import com.minera.dao.MinaDAO;
import com.minera.model.Empleado;
import com.minera.model.Equipo;
import com.minera.model.Mina;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class MineraController {
    private MinaDAO minaDAO;
    private EmpleadoDAO empleadoDAO;
    private EquipoDAO equipoDAO;
    private Scanner scanner;

    public MineraController() {
        this.minaDAO = new MinaDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.equipoDAO = new EquipoDAO();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenuPrincipal() {
        while (true) {
            limpiarPantalla();
            System.out.println("SISTEMA DE GESTION MINERA v2.0");
            System.out.println("=====================================");
            System.out.println("1. Listar todas las minas");
            System.out.println("2. Crear nueva mina");
            System.out.println("3. Gestion de empleados");
            System.out.println("4. Gestion de equipos");
            System.out.println("5. Reportes de produccion");
            System.out.println("6. Salir");
            System.out.print("\nSeleccione una opcion: ");

            int opcion = obtenerOpcion();
            
            switch (opcion) {
                case 1:
                    listarMinas();
                    break;
                case 2:
                    crearMina();
                    break;
                case 3:
                    menuEmpleados();
                    break;
                case 4:
                    menuEquipos();
                    break;
                case 5:
                    mostrarReportes();
                    break;
                case 6:
                    System.out.println("Gracias por usar el sistema!");
                    return;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            
            pausa();
        }
    }

    private void menuEmpleados() {
        while (true) {
            limpiarPantalla();
            System.out.println("GESTION DE EMPLEADOS");
            System.out.println("=".repeat(50));
            System.out.println("1. Listar todos los empleados");
            System.out.println("2. Crear nuevo empleado");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione: ");

            int opcion = obtenerOpcion();
            switch (opcion) {
                case 1:
                    listarEmpleados();
                    break;
                case 2:
                    crearEmpleado();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            pausa();
        }
    }

    private void menuEquipos() {
        while (true) {
            limpiarPantalla();
            System.out.println("GESTION DE EQUIPOS");
            System.out.println("=".repeat(50));
            System.out.println("1. Listar todos los equipos");
            System.out.println("2. Crear nuevo equipo");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione: ");

            int opcion = obtenerOpcion();
            switch (opcion) {
                case 1:
                    listarEquipos();
                    break;
                case 2:
                    crearEquipo();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            pausa();
        }
    }

    private void listarEmpleados() {
        limpiarPantalla();
        System.out.println("LISTA DE EMPLEADOS");
        System.out.println("=".repeat(80));
        
        List<Empleado> empleados = empleadoDAO.obtenerTodos();
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        
        for (Empleado emp : empleados) {
            System.out.println(emp);
        }
    }

    private void crearEmpleado() {
        limpiarPantalla();
        System.out.println("CREAR NUEVO EMPLEADO");
        System.out.println("=".repeat(50));
        
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine().trim();
        
        System.out.print("Cedula: ");
        String cedula = scanner.nextLine().trim();
        if (empleadoDAO.existeCedula(cedula)) {
            System.out.println("Cedula ya registrada.");
            return;
        }
        
        System.out.print("Cargo (ej: Operador, Supervisor): ");
        String cargo = scanner.nextLine().trim();
        
        System.out.print("ID de la mina (1,2,3...): ");
        int minaId = obtenerOpcion();
        
        System.out.print("Salario: $");
        double salario = obtenerDouble();
        if (salario < 0) {
            System.out.println("Salario invalido.");
            return;
        }
        
        System.out.print("Fecha contratacion (yyyy-MM-dd): ");
        LocalDate fechaContratacion;
        try {
            fechaContratacion = LocalDate.parse(scanner.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (Exception e) {
            System.out.println("Formato invalido. Use yyyy-MM-dd");
            return;
        }
        
        Empleado nuevoEmpleado = new Empleado(nombre, cedula, cargo, minaId, salario);
        nuevoEmpleado.setFechaContratacion(fechaContratacion);
        empleadoDAO.crearEmpleado(nuevoEmpleado);
    }

    private void listarEquipos() {
        limpiarPantalla();
        System.out.println("LISTA DE EQUIPOS");
        System.out.println("=".repeat(80));
        
        List<Equipo> equipos = equipoDAO.obtenerTodos();
        if (equipos.isEmpty()) {
            System.out.println("No hay equipos registrados.");
            return;
        }
        
        for (Equipo eq : equipos) {
            System.out.println(eq);
        }
    }

    private void crearEquipo() {
        limpiarPantalla();
        System.out.println("CREAR NUEVO EQUIPO");
        System.out.println("=".repeat(50));
        
        System.out.print("Nombre del equipo: ");
        String nombre = scanner.nextLine().trim();
        
        System.out.print("Tipo (Camion, Perforadora, Excavadora): ");
        String tipo = scanner.nextLine().trim();
        
        System.out.print("ID de la mina (1,2,3...): ");
        int minaId = obtenerOpcion();
        
        System.out.print("Fecha adquisicion (yyyy-MM-dd): ");
        LocalDate fechaAdquisicion;
        try {
            fechaAdquisicion = LocalDate.parse(scanner.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (Exception e) {
            System.out.println("Formato invalido. Use yyyy-MM-dd");
            return;
        }
        
        Equipo nuevoEquipo = new Equipo(nombre, tipo, minaId, fechaAdquisicion);
        equipoDAO.crearEquipo(nuevoEquipo);
    }

    private void listarMinas() {
        limpiarPantalla();
        System.out.println("LISTA DE MINAS REGISTRADAS");
        System.out.println("=".repeat(80));
        
        List<Mina> minas = minaDAO.obtenerTodas();
        if (minas.isEmpty()) {
            System.out.println("No hay minas registradas.");
            return;
        }
        
        for (Mina mina : minas) {
            System.out.println(mina);
        }
    }

    private void crearMina() {
        limpiarPantalla();
        System.out.println("CREAR NUEVA MINA");
        System.out.println("=".repeat(80));
        
        System.out.print("Nombre de la mina: ");
        String nombre = scanner.nextLine().trim();
        
        if (minaDAO.existeMina(nombre)) {
            System.out.println("Ya existe una mina con ese nombre.");
            return;
        }
        
        System.out.print("Ubicacion: ");
        String ubicacion = scanner.nextLine().trim();
        
        System.out.print("Tipo de recurso (oro, plata, cobre): ");
        String tipoRecurso = scanner.nextLine().trim();
        
        System.out.print("Fecha de apertura (yyyy-MM-dd): ");
        LocalDate fechaApertura;
        try {
            fechaApertura = LocalDate.parse(scanner.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (Exception e) {
            System.out.println("Formato de fecha invalido. Use yyyy-MM-dd");
            return;
        }

        Mina nuevaMina = new Mina(nombre, ubicacion, tipoRecurso, fechaApertura);
        minaDAO.crearMina(nuevaMina);
    }

    private void mostrarReportes() {
        limpiarPantalla();
        System.out.println("REPORTES EJECUTIVOS");
        System.out.println("=".repeat(80));
        System.out.println("Produccion total mes actual: 1,250 toneladas");
        System.out.println("Valor estimado: $2,450,000 USD");
        System.out.println("Eficiencia operativa: 92.5%");
        System.out.println("\nMINAS MAS PRODUCTIVAS:");
        System.out.println("1. Mina El Dorado     - 650 ton ($1,300,000)");
        System.out.println("2. Mina San Jose      - 380 ton ($760,000)");
        System.out.println("3. Mina La Esperanza  - 220 ton ($390,000)");
    }

    private int obtenerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double obtenerDouble() {
        try {
            return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
    }

    private void pausa() {
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}
