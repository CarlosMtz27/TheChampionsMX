package mx.uacm.edu.championsmx.test;

import mx.uacm.edu.championsmx.modelo.Posicion;
import mx.uacm.edu.championsmx.servicio.PosicionServicesImpl;

import java.util.List;

public class TestPosicionServicioImplement {

    public static void main(String[] args) {
        PosicionServicesImpl service = new PosicionServicesImpl();

        // Listar todas las posiciones
        System.out.println("=== Listar todas las posiciones ===");
        List<Posicion> posiciones = service.listarTodasLasPosiciones();
        for (Posicion p : posiciones) {
            System.out.println("ID: " + p.getId() + " | Nombre: " + p.getNombre());
        }

        // Buscar una posición por ID
        System.out.println("\n=== Buscar posición por ID ===");
        Long idBuscado = 2L; // Cambia según IDs existentes en tu BD
        Posicion pos = service.buscarPosicionPorId(idBuscado);
        if (pos != null) {
            System.out.println("ID: " + pos.getId() + " | Nombre: " + pos.getNombre());
        } else {
            System.out.println("No se encontró la posición con ID " + idBuscado);
        }
    }
}
