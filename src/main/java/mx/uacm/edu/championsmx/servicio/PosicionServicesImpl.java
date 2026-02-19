package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.dao.IPosicionDao;
import mx.uacm.edu.championsmx.dao.PosicionesDaoImplement;
import mx.uacm.edu.championsmx.modelo.Posicion;

import java.util.List;

public class PosicionServicesImpl implements IposicionServices{
    private final IPosicionDao posicionDao;

    // Constructor
    public PosicionServicesImpl() {
        this.posicionDao = new PosicionesDaoImplement();
    }

    @Override
    public void guardarPosicion(Posicion posicion) {
        posicionDao.guardar(posicion);
    }

    @Override
    public void actualizarPosicion(Posicion posicion) {
        posicionDao.guardar(posicion);
    }

    @Override
    public void eliminarPosicion(Long id) {
        posicionDao.eliminar(id);
    }

    @Override
    public Posicion buscarPosicionPorId(Long id) {
        return posicionDao.buscarPorId(id);
    }

    @Override
    public List<Posicion> listarTodasLasPosiciones() {
        return posicionDao.listarTodos();
    }
}
