package mx.uacm.edu.championsmx.dao;

import mx.uacm.edu.championsmx.modelo.Jugador;

import java.util.List;

public interface IJugadorDao {
    void guardar(Jugador jugador);
    void actualizar(Jugador jugador);
    void eliminar(Long id);
    Jugador buscarPorId(Long id);
    List<Jugador> listarTodos();
    List<Jugador> buscarPorEquipo(Long equipoId);
    List<Jugador> buscarPorPosicion(Long posicionId);
}
