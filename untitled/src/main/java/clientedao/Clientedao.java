


package clientedao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

 class ClienteDAO{

    private static final String PERSISTENCE_UNIT_NAME = "miUnidad";
    private EntityManagerFactory emf;

    public ClienteDAO() {

        emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
    }


    public void agregarCliente(ClienteDAO cliente) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public List<ClienteDAO> listarClientes() {
        EntityManager em = emf.createEntityManager();
        List<ClienteDAO> lista = em.createQuery("SELECT c FROM Cliente c", ClienteDAO.class).getResultList();
        em.close();
        return lista;
    }


    public void actualizarCliente(ClienteDAO cliente) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(cliente); // actualiza los datos
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public void eliminarCliente(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            ClienteDAO c = em.find(ClienteDAO.class, id); // busca por ID
            if (c != null) {
                em.remove(c);
            } else {
                System.out.println("Cliente no encontrado con ID: " + id);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public List<ClienteDAO> buscarPorCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        List<ClienteDAO> lista = em.createQuery("SELECT c FROM Cliente c WHERE c.ciudad = :ciudad", ClienteDAO.class)
                .setParameter("ciudad", ciudad)
                .getResultList();
        em.close();
        return lista;
    }


    public void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    public void close() {
    }
}
