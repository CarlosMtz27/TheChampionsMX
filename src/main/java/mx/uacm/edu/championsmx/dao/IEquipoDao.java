package mx.uacm.edu.championsmx.dao;

import mx.uacm.edu.championsmx.modelo.Equipo;

import java.util.List;

public interface IEquipoDao {
    void agregarEquipo(Equipo equipo);
    void actualizarEquipo(Long id, Equipo equipo);
    void eliminarEquipo(Long id);
    Equipo obtenerEquipo(Long id);
    public List<Equipo> obtenerEquipos();
    Equipo obtenerEquipoPorNombre(String nombreEquipo);
}
