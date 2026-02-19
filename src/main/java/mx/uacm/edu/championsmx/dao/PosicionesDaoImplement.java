package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import mx.uacm.edu.championsmx.modelo.Posicion;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.util.List;

public class PosicionesDaoImplement  implements IPosicionDao {


    @Override
    public void guardar(Posicion posicion) {
        EntityManager em = JPAUtils.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(posicion);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(Posicion posicion) {
        EntityManager em = JPAUtils.getEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(posicion);
            em.getTransaction().commit();
        } finally {
            em.close();
        }

    }

    @Override
    public void eliminar(Long id) {
        EntityManager em = JPAUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            Posicion posicion = em.find(Posicion.class, id);
            if (posicion != null) {
                em.remove(posicion);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public Posicion buscarPorId(Long id) {
        EntityManager em = JPAUtils.getEntityManager();
        try {
            return em.find(Posicion.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Posicion> listarTodos() {
        EntityManager em = JPAUtils.getEntityManager();
        try {
            TypedQuery<Posicion> query = em.createQuery("SELECT p FROM Posicion p", Posicion.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
