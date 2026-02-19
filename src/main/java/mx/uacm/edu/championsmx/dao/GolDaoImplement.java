package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import mx.uacm.edu.championsmx.modelo.Gol;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.util.List;

//Clase con la implementacion de los metodos de la interfaz
//Solo se encarga de interactuar con la base de datos
public class GolDaoImplement implements IGolDao {
    //realizamos la conexion mediante el entity manager
    private EntityManager em;

    public GolDaoImplement() {
        this.em = JPAUtils.getEntityManager();
    }

    @Override
    public List<Object[]> obtenerGoleadores(int top) {
        return em.createQuery(
                        "SELECT g.jugador.nombre, COUNT(g) " +
                                "FROM Gol g " +
                                "GROUP BY g.jugador.id, g.jugador.nombre " +
                                "ORDER BY COUNT(g) DESC", Object[].class)
                .setMaxResults(top)
                .getResultList();
    }

    @Override
    public void agregarGol(Gol gol) {
        em.getTransaction().begin();
        em.persist(gol);
        em.getTransaction().commit();

    }

    // Metodo genérico para manejar transacciones
    private void executeTransaction(java.util.function.Consumer<EntityManager> action, String errorMsg) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            action.accept(em);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException(errorMsg, e);
        }
    }
}
