package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.modelo.Partido;

import java.util.List;

public interface PartidoService {

    public List<Partido> listarPartido();
    public void crearPartido(Partido partido);
    public void eliminarPartido(Long id);
    public Partido obtenerPartido(Long id);
}
