package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.dao.IJugadorDao;
import mx.uacm.edu.championsmx.dao.JugadoresDaoImplement;
import mx.uacm.edu.championsmx.modelo.Jugador;

import java.util.List;

public class JugadorServicesImpl implements IJugadorServices{
    IJugadorDao jugadorDao;

    public JugadorServicesImpl() {
        this.jugadorDao = new JugadoresDaoImplement();
    }

    @Override
    public Jugador guardarJugador(Jugador jugador) {
        jugadorDao.guardar(jugador);
        return jugador;
    }

    @Override
    public void actualizarJugador(Jugador jugador) {
        jugadorDao.actualizar(jugador);
    }

    @Override
    public void eliminarJugador(Long id) {
        jugadorDao.eliminar(id);
    }

    @Override
    public Jugador buscarJugadorPorId(Long id) {
        return jugadorDao.buscarPorId(id);
    }

    @Override
    public List<Jugador> listarTodosLosJugadores() {
        return jugadorDao.listarTodos();
    }

    @Override
    public List<Jugador> buscarJugadoresPorEquipo(Long equipoId) {
        return jugadorDao.buscarPorEquipo(equipoId);
    }

    @Override
    public List<Jugador> buscarJugadoresPorPosicion(Long posicionId) {
        return jugadorDao.buscarPorPosicion(posicionId);
    }
}
