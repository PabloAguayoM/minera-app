package com.minera;

import com.minera.controller.MineraController;
import com.minera.dao.DatabaseInitializer;

public class AppMinera {
    public static void main(String[] args) {
        try {
            System.out.println("INICIANDO SISTEMA DE GESTION MINERA...");
            System.out.println("=".repeat(50));

            new DatabaseInitializer().inicializar();
            
            MineraController controller = new MineraController();
            controller.mostrarMenuPrincipal();
            
        } catch (Exception e) {
            System.err.println("Error critico: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
