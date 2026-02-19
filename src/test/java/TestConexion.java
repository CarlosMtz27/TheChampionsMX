import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestConexion {
    public static void main(String[] args) {
        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("ChampionsMx");
            EntityManager em = emf.createEntityManager();

            System.out.println("✅ Conexión exitosa a la base de datos!");

            em.close();
            emf.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
