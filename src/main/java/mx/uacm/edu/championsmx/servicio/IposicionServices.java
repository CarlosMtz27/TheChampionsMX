package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.modelo.Posicion;

import java.util.List;

public interface IposicionServices {
    void guardarPosicion(Posicion posicion);
    void actualizarPosicion(Posicion posicion);
    void eliminarPosicion(Long id);
    Posicion buscarPosicionPorId(Long id);
    List<Posicion> listarTodasLasPosiciones();
}
