package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.dao.EquipoDaoImplement;
import mx.uacm.edu.championsmx.dao.IEquipoDao;
import mx.uacm.edu.championsmx.modelo.Equipo;

import java.util.List;

public class EquipoServiceImplement implements IEquipoService {

    private final IEquipoDao equipoDao;

    public EquipoServiceImplement() {
        this.equipoDao = new EquipoDaoImplement();
    }

    @Override
    public List<Equipo> getEquipos() {
        return equipoDao.obtenerEquipos();
    }

    @Override
    public Equipo getEquipo(int id) {
        return equipoDao.obtenerEquipo((long) id);
    }

    @Override
    public Equipo getEquipo(String nombreEquipo) {
        return equipoDao.obtenerEquipos()
                .stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombreEquipo))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void crearEquipo(Equipo equipo) {
        equipoDao.agregarEquipo(equipo);
    }

    @Override
    public void actualizarEquipo(Equipo equipo) {
        equipoDao.actualizarEquipo(equipo.getId(), equipo);
    }

    @Override
    public void eliminarEquipo(int id) {
        equipoDao.eliminarEquipo((long) id);
    }
}
