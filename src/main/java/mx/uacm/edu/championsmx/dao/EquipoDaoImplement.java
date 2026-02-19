package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.util.JPAUtils;


import java.util.List;

public class EquipoDaoImplement implements IEquipoDao {

    private final EntityManager em;

    public EquipoDaoImplement() {
        this.em = JPAUtils.getEntityManager();
    }

    public List<Equipo> obtenerEquipos() {
        TypedQuery<Equipo> query = em.createQuery("SELECT e FROM Equipo e", Equipo.class);
        return query.getResultList();
    }

    @Override
    public Equipo obtenerEquipoPorNombre(String nombreEquipo) {
        try {
            // Creamos un TypedQuery para buscar el equipo por nombre
            TypedQuery<Equipo> query = em.createQuery(
                    "SELECT e FROM Equipo e WHERE LOWER(e.nombre) = LOWER(:nombre)", Equipo.class);
            query.setParameter("nombre", nombreEquipo);

            // Retornamos el primer resultado o null si no existe
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public  void agregarEquipo(Equipo equipo){
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(equipo);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive()){
                tx.rollback();
                throw  new RuntimeException("Error al agregar equipo");
            }
        }
    }

    public void eliminarEquipo(Long id){
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            Equipo equipo = em.find(Equipo.class, id);
            if (equipo != null){
                em.remove(equipo);
            }
            tx.commit();
        } catch (Exception e){
            if (tx.isActive()){
                tx.rollback();
                throw  new RuntimeException("Error al eliminar equipo");
            }
        }
    }

    @Override
    public Equipo obtenerEquipo(Long id) {
        return em.find(Equipo.class, id);
    }

    public void actualizarEquipo(Long id, Equipo equipo) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Equipo equipoActualizado = em.merge(equipo);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
                throw new RuntimeException("Error al actualizar equipo");
            }
        }
    }
    // Metodo generico para manejar transacciones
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
