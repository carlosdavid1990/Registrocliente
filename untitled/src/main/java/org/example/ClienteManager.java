package org.example;

import entities.ConexionJPA;
import jakarta.persistence.EntityManager;
import org.clientes.Cliente;
import java.util.List;

public class ClienteManager {


    public static void agregarCliente(Cliente cliente) {
        EntityManager em = ConexionJPA.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
            System.out.println("✅ Cliente guardado correctamente.");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al guardar cliente: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public List<Cliente> listarClientes() {
        EntityManager em = ConexionJPA.emf.createEntityManager();
        List<Cliente> clientes = em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                .getResultList();

        if (clientes.isEmpty()) {
            System.out.println("⚠️ No hay clientes registrados.");
        } else {
            System.out.println("\n📋 LISTA DE CLIENTES:");
            for (Cliente c : clientes) {
                System.out.println("ID: " + c.getId() +
                        " | Nombre: " + c.getNombre() +
                        " | Ciudad: " + c.getCiudad() +
                        " | Teléfono: " + c.getTelefono());
            }
        }

        em.close();
        return clientes;
    }

    public void actualizarCliente(int id, String nuevaCiudad, String nuevoTelefono) {
        EntityManager em = ConexionJPA.emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, id);
            if (cliente != null) {
                cliente.setCiudad(nuevaCiudad);
                cliente.setTelefono(nuevoTelefono);
                em.merge(cliente);
                em.getTransaction().commit();
                System.out.println("✅ Cliente actualizado correctamente.");
            } else {
                System.out.println("❌ Cliente no encontrado.");
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public void eliminarCliente(int idEliminar) {
        EntityManager em = ConexionJPA.emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, idEliminar);
            if (cliente != null) {
                em.remove(cliente);
                em.getTransaction().commit();
                System.out.println("✅ Cliente eliminado correctamente.");
            } else {
                System.out.println("❌ Cliente no encontrado.");
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public void buscarPorCiudad(String ciudadBuscar) {
        EntityManager em = ConexionJPA.emf.createEntityManager();
        try {
            List<Cliente> clientes = em.createQuery(
                            "SELECT c FROM Cliente c WHERE c.ciudad = :ciudad", Cliente.class)
                    .setParameter("ciudad", ciudadBuscar)
                    .getResultList();

            if (clientes.isEmpty()) {
                System.out.println("❌ No hay clientes en esa ciudad.");
            } else {
                System.out.println("✅ Clientes encontrados:");
                for (Cliente c : clientes) {
                    System.out.println("ID: " + c.getId() +
                            " | Nombre: " + c.getNombre() +
                            " | Ciudad: " + c.getCiudad());
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Error al buscar por ciudad: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}

