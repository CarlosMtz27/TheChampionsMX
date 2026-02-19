package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.dao.GolDaoImplement;
import mx.uacm.edu.championsmx.dao.IGolDao;
import mx.uacm.edu.championsmx.modelo.Gol;

import java.util.List;

//Clase que se encarga de la logica del negocio de los goles
//validaciones, etc
//Llama a los daos para realizar las consultas
public class GolServiceImplement implements GolService{
    private IGolDao golDao;

    public GolServiceImplement() {
        this.golDao = new GolDaoImplement();
    }

    @Override
    public List<Object[]> obtenerTopGoleadores(int top) {
        return golDao.obtenerGoleadores(top);
    }

    @Override
    public void agregarGol(Gol gol) {
        if(gol.getMinuto() < 0 || gol.getMinuto() > 100) {
            throw new IllegalArgumentException("El valor minuto invalido");
        }
        golDao.agregarGol(gol);
    }

    public static void main(String[] args) {
        GolService golService = new GolServiceImplement();

        // Pedir el top 5 goleadores (cambiamos el número si queremos mas o menos)
        List<Object[]> topGoleadores = golService.obtenerTopGoleadores(5);

        //pruebas
        System.out.println("=== TOP GOLEADORES ===");
        int i = 1;
        for (Object[] fila : topGoleadores) {
            String nombre = (String) fila[0];
            Number goles = (Number) fila[1];
            System.out.println(i + ". " + nombre + " - " + goles + " goles");
            i++;
        }
    }
}
