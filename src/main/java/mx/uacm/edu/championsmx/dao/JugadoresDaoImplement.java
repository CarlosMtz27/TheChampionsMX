package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.*;
import mx.uacm.edu.championsmx.modelo.Jugador;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.util.List;

public class JugadoresDaoImplement implements IJugadorDao{
    private EntityManager em;

    public JugadoresDaoImplement() {
        this.em = JPAUtils.getEntityManager();
    }

    @Override
    public void guardar(Jugador jugador) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(jugador);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al guardar jugador", e);
        }
    }

    @Override
    public void actualizar(Jugador jugador) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(jugador);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar jugador", e);
        }
    }

    @Override
    public void eliminar(Long id) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Jugador j = em.find(Jugador.class, id);
            if (j != null) em.remove(j);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar jugador", e);
        }
    }

    @Override
    public Jugador buscarPorId(Long id) {
        return em.find(Jugador.class, id);
    }

    @Override
    public List<Jugador> listarTodos() {
        TypedQuery<Jugador> query = em.createQuery("SELECT j FROM Jugador j", Jugador.class);
        return query.getResultList();
    }

    @Override
    public List<Jugador> buscarPorEquipo(Long equipoId) {
        TypedQuery<Jugador> query = em.createQuery(
                "SELECT j FROM Jugador j WHERE j.equipo.id = :equipoId", Jugador.class);
        query.setParameter("equipoId", equipoId);
        return query.getResultList();
    }

    @Override
    public List<Jugador> buscarPorPosicion(Long posicionId) {
        TypedQuery<Jugador> query = em.createQuery(
                "SELECT j FROM Jugador j WHERE j.posicion.id = :posicionId", Jugador.class);
        query.setParameter("posicionId", posicionId);
        return query.getResultList();
    }
}
