package mx.uacm.edu.championsmx.controlador;

import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.servicio.EquipoServiceImplement;
import mx.uacm.edu.championsmx.vista.componentes.PanelEquipos;
import mx.uacm.edu.championsmx.vista.modales.ModalAgregarEquipo;
import javax.swing.*;
import java.util.List;

public class ControladorAgregarEquipo {
    private final ModalAgregarEquipo vista;
    private final PanelEquipos panelEquipos;
    private final EquipoServiceImplement servicio;

    public ControladorAgregarEquipo(ModalAgregarEquipo vista, PanelEquipos panelEquipos) {
        this.vista = vista;
        this.panelEquipos = panelEquipos;
        this.servicio = new EquipoServiceImplement();

        vista.getBtnGuardar().addActionListener(e -> guardarEquipo());
    }

    private void guardarEquipo() {
        String nombre = vista.getTxtNombreEquipo().getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "El nombre no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Equipo nuevo = new Equipo();
        nuevo.setNombre(nombre);
        servicio.crearEquipo(nuevo);
        List<Equipo> actualizados = servicio.getEquipos();
        panelEquipos.mostrarEquipos(actualizados);
        vista.dispose();
    }
}