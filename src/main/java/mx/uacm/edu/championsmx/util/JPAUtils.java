package mx.uacm.edu.championsmx.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtils {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("ChampionsMx");

    // Devuelve un EntityManager nuevo
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // Cierra el EntityManagerFactory al final de la aplicación
    public static void close() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}
