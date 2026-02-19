package mx.uacm.edu.championsmx.dao;

import mx.uacm.edu.championsmx.modelo.Partido;

import java.util.List;

public interface IPartidoDao {
    List<Partido> obtenerPartidos();
    void agregarPartido(Partido partido);
    void eliminarPartido(Long id);
    Partido obetenerPartidoId(Long id);
}
