package com.rentaCarros.main;

import com.rentaCarros.modelos.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Carro carro1 = new Carro("Toyota", "Corolla", 50);
        Carro carro2 = new Carro("Honda", "Civic", 60);
        Carro carro3 = new Carro("Nissan", "Sentra", 45);

        boolean ejecutar = true;

        while (ejecutar) {

            System.out.println("=== SISTEMA DE RENTA DE CARROS ===");


            System.out.print("Ingrese nombre del cliente: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese cédula: ");
            String cedula = sc.nextLine();

            System.out.print("Ingrese edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Ingrese teléfono (8 dígitos): ");
            String telefono = sc.nextLine();

            System.out.print("¿Tiene licencia? (si/no): ");
            String respuesta = sc.nextLine();
            boolean licencia = respuesta.equalsIgnoreCase("si");

            Cliente cliente = new Cliente(nombre, cedula, licencia, edad, telefono);

            if (!cliente.esValidoParaAlquilar()) {
                System.out.println(" Error: El cliente no cumple con los requisitos.");
            } else {
                System.out.println(" Cliente registrado con éxito.");
                System.out.println("Nota: Se aplicará un seguro obligatorio de $300.");

                System.out.println("\n--- LISTA DE Carros ---");
                System.out.println("1. " + carro1);
                System.out.println("2. " + carro2);
                System.out.println("3. " + carro3);
                System.out.print("Seleccione una opción: ");

                int opcion = sc.nextInt();
                Carro seleccionado = null;

                // Switch con formato clásico
                switch (opcion) {
                    case 1:
                        seleccionado = carro1;
                        break;
                    case 2:
                        seleccionado = carro2;
                        break;
                    case 3:
                        seleccionado = carro3;
                        break;
                    default:
                        System.out.println(" Opción de carro no válida.");
                        break;
                }

                if (seleccionado != null) {
                    // Validamos disponibilidad
                    if (seleccionado.isDisponible()) {
                        System.out.print("¿Cuántos días desea alquilar?: ");
                        int dias = sc.nextInt();
                        sc.nextLine();

                        Alquiler alquiler = new Alquiler(1, cliente, seleccionado, dias);
                        seleccionado.alquilar();

                        System.out.println("\n--- RESUMEN DE RENTA ---");
                        System.out.println("Total a pagar: $" + alquiler.calcularCosto());
                        System.out.println("Renta procesada correctamente");
                    } else {
                        System.out.println(" Lo sentimos: El " + seleccionado.getMarca() + " ya está alquilado.");
                        sc.nextLine();
                    }
                }
            }

            // Preguntar si desea continuar o salir
            System.out.print("\n¿Desea realizar otra operación? (si/no): ");
            String continuar = sc.nextLine();

            if (continuar.equalsIgnoreCase("no")) {
                ejecutar = false;
            }
        }
        sc.close();
    }
}