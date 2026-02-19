package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.modelo.Equipo;

import java.util.List;

public interface IEquipoService {
    public List<Equipo> getEquipos();
    public Equipo getEquipo(int id);
    public Equipo getEquipo(String nombreEquipo);
    public void crearEquipo(Equipo equipo);
    public void actualizarEquipo(Equipo equipo);
    public void eliminarEquipo(int id);
}
