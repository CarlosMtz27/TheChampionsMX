import mx.uacm.edu.championsmx.dao.IGolDao;
import mx.uacm.edu.championsmx.modelo.Gol;
import mx.uacm.edu.championsmx.servicio.GolService;
import mx.uacm.edu.championsmx.servicio.GolServiceImplement;

import java.util.ArrayList;
import java.util.List;

public class TestGolServiceImplement {
    public static void main(String[] args) {
        // Implementación ficticia de IGolDao
        IGolDao golDaoFalso = new IGolDao() {
            @Override
            public List<Object[]> obtenerGoleadores(int top) {
                // Simula un ranking de goleadores
                List<Object[]> ranking = new ArrayList<>();
                ranking.add(new Object[]{"Jugador 1", 7});
                ranking.add(new Object[]{"Jugador 2", 5});
                ranking.add(new Object[]{"Jugador 3", 3});
                return ranking.subList(0, Math.min(top, ranking.size()));
            }

            @Override
            public void agregarGol(Gol gol) {
            }
        };

        // Crear el servicio con el dao falso
        GolService servicio = new GolServiceImplement();

        // Probar únicamente el método obtenerTopGoleadore
        System.out.println("Top goleadores:");
        List<Object[]> top = servicio.obtenerTopGoleadores(2);

        for (Object[] fila : top) {
            System.out.println("Jugador: " + fila[0] + " - Goles: " + fila[1]);
        }
    }
}
