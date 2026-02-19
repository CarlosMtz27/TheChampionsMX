package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.util.List;

public class PartidoDaoImplement implements IPartidoDao {

    private final EntityManager em;

    public PartidoDaoImplement() {
        this.em = JPAUtils.getEntityManager();
    }


    @Override
    public List<Partido> obtenerPartidos() {
        TypedQuery<Partido> query = em.createQuery("SELECT p FROM Partido p", Partido.class);
        return query.getResultList();
    }

    @Override
    public void agregarPartido(Partido partido) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(partido);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al agregar partido", e);
        }
    }

    @Override
    public void eliminarPartido(Long id) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Partido partido = em.find(Partido.class, id);
            if (partido != null) em.remove(partido);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar partido", e);
        }
    }

    @Override
    public Partido obetenerPartidoId(Long id) {
        return em.find(Partido.class, id);
    }
}
