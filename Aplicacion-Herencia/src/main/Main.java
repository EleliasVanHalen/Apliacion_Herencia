package main;

import models.EmpleadoPorHoras;
import models.EmpleadoTiempoCompleto;

public class Main {
    public static void main(String[] args) {

        // Empleado fijo
        EmpleadoTiempoCompleto empleado1 = new EmpleadoTiempoCompleto("Carlos", 1200);

        // Empleado por horas
        EmpleadoPorHoras empleado2 =  new EmpleadoPorHoras("María", 8,  50);


        System.out.println("=== EMPLEADO TIEMPO COMPLETO ===");
        System.out.println(empleado1);

        System.out.println("\n=== EMPLEADO POR HORAS ===");
        System.out.println(empleado2);
    }
}
