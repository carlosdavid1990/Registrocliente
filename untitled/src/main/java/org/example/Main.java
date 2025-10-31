package org.example;


import org.clientes.Cliente;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteManager clienteManager = new ClienteManager();
        List < Cliente > clientes = new LinkedList<>();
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
            while (!sc.hasNextInt()) {
                System.out.print("Por favor ingresa un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();


            switch (opcion) {
                case 1:
                    Cliente nuevoCliente = new Cliente();
                    System.out.print("Nombre: ");
                    nuevoCliente.setNombre(String.valueOf(sc.nextLine()));
                    System.out.print("Apellidos: ");
                    nuevoCliente.setApellidos(String.valueOf(sc.nextLine()));
                    System.out.print("Ciudad: ");
                    nuevoCliente.setCiudad(String.valueOf(sc.nextLine()));
                    System.out.print("Teléfono: ");
                    nuevoCliente.setTelefono(String.valueOf(sc.nextLine()));
                    System.out.print("sexo: ");
                    nuevoCliente.setSexo(String.valueOf(sc.nextLine()));
                    System.out.print("fecha de nacimiento: ");
                    nuevoCliente.setFechaNacimiento(String.valueOf(sc.nextLine()));
                    System.out.print("email: ");
                  nuevoCliente.setEmail(String.valueOf(sc.nextLine()));
                  ClienteManager.agregarCliente(nuevoCliente);
                  break;



                case 2:
                    List<Cliente> lista = clienteManager.listarClientes();
                    if (lista == null || lista.isEmpty()) {
                        System.out.println("⚠️ No hay clientes registrados.");
                    } else {
                        for (Cliente cl : lista) {
                            System.out.println(cl);
                        }
                    }
                    break;

                case 3:

                    List<Cliente> listaActualizar = clienteManager.listarClientes();
                    if (listaActualizar == null || listaActualizar.isEmpty()) {
                        break;
                    }

                    System.out.print("ID del cliente a actualizar: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nueva ciudad: ");
                    String nuevaCiudad = sc.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    String nuevoTelefono = sc.nextLine();
                    clienteManager.actualizarCliente(idActualizar, nuevaCiudad, nuevoTelefono);
                    break;

                case 4:

                    List<Cliente> listaEliminar = clienteManager.listarClientes();
                    if (listaEliminar == null || listaEliminar.isEmpty()) {
                        break;
                    }

                    System.out.print("ID del cliente a eliminar: ");
                    int idEliminar = sc.nextInt();
                    sc.nextLine();
                    clienteManager.eliminarCliente(idEliminar);
                    break;





                case 5:
                    System.out.print("Ciudad a buscar: ");
                    String ciudadBuscar = sc.nextLine();
                    clienteManager.buscarPorCiudad(ciudadBuscar);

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



