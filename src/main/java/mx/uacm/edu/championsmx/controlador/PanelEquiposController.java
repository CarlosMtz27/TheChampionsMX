package mx.uacm.edu.championsmx.controlador;

import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.servicio.EquipoServiceImplement;
import mx.uacm.edu.championsmx.vista.componentes.PanelEquipos;

import java.util.List;

public class PanelEquiposController {
    private final PanelEquipos vista;
    private final EquipoServiceImplement equipoServiceImplement;

    public PanelEquiposController(PanelEquipos vista) {
        this.vista = vista;
        equipoServiceImplement = new EquipoServiceImplement();
    }
    public void setEquipos(List<Equipo> equipos) {
        vista.mostrarEquipos(equipos);
    }

    public List<Equipo> obtenerTodos() {
        return equipoServiceImplement.getEquipos();
    }

}
