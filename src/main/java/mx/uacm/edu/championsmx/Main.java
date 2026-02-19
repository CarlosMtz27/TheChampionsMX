package mx.uacm.edu.championsmx;

import mx.uacm.edu.championsmx.controlador.VistaPrincipalController;
import mx.uacm.edu.championsmx.dao.PartidoDaoImplement;
import mx.uacm.edu.championsmx.servicio.PartidoService;
import mx.uacm.edu.championsmx.servicio.PartidoServiceImplement;
import mx.uacm.edu.championsmx.vista.VistaPrincipal;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {

            PartidoService partidoService = new PartidoServiceImplement();
            VistaPrincipal vista = new VistaPrincipal();

            // Crear Controlador y vincular
            new VistaPrincipalController(vista, partidoService);

            // Mostrar la vista
            vista.setVisible(true);
        });
    }
}
