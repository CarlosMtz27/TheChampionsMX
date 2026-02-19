package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.modelo.Jugador;

import java.util.List;

public interface IJugadorServices {
    Jugador guardarJugador(Jugador jugador);
    void actualizarJugador(Jugador jugador);
    void eliminarJugador(Long id);
    Jugador buscarJugadorPorId(Long id);
    List<Jugador> listarTodosLosJugadores();
    List<Jugador> buscarJugadoresPorEquipo(Long equipoId);
    List<Jugador> buscarJugadoresPorPosicion(Long posicionId);
}
