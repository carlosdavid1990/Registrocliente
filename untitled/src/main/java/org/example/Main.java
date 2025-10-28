package org.example;

import org.example.ClienteManager;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteManager manager = new ClienteManager();
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ DE CLIENTES ---");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Buscar por ciudad");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellidos: ");
                    String apellidos = sc.nextLine();
                    System.out.print("Ciudad: ");
                    String ciudad = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();
                    System.out.print("sexo: ");
                    String sexo = sc.nextLine();
                    System.out.print("fecha de nacimiento: ");
                    String fechaNacimiento = sc.nextLine();
                    System.out.print("email: ");
                    String email = sc.nextLine();


                    if (nombre.isEmpty() || apellidos.isEmpty() ) {
                        System.out.println("⚠️ El nombre y los apellidos son obligatorios.");
                    } else {
                        manager.agregarCliente(nombre, apellidos, ciudad, telefono, sexo, fechaNacimiento, email);
                    }
                    break;

                case 2:
                    manager.listarClientes();

                    break;

                case 3:
                    System.out.print("ID del cliente a actualizar: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nueva ciudad: ");
                    String nuevaCiudad = sc.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    String nuevoTelefono = sc.nextLine();
                    manager.actualizarCliente(idActualizar, nuevaCiudad, nuevoTelefono);
                    break;

                case 4:
                    System.out.print("ID del cliente a eliminar: ");
                    int idEliminar = sc.nextInt();
                    manager.eliminarCliente(idEliminar);
                    break;

                case 5:
                    System.out.print("Ciudad a buscar: ");
                    String ciudadBuscar = sc.nextLine();
                    manager.buscarPorCiudad(ciudadBuscar);
                    break;

                case 6:
                    System.out.println("👋 Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida, intenta otra vez.");
            }

        } while (opcion != 6);

        sc.close();
    }
}



