package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.dao.IPartidoDao;
import mx.uacm.edu.championsmx.dao.PartidoDaoImplement;
import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.util.List;

public class PartidoServiceImplement implements PartidoService{

    private final IPartidoDao partidoDao;

    public PartidoServiceImplement() {
        this.partidoDao = new PartidoDaoImplement();
    }

    @Override
    public List<Partido> listarPartido() {
        return partidoDao.obtenerPartidos();
    }

    @Override
    public void crearPartido(Partido partido) {
        if (partido.getEquipoLocal() == null || partido.getEquipoVisitante() == null) {
            throw new IllegalArgumentException("Los equipos no pueden ser nulos");
        }
        partidoDao.agregarPartido(partido);
    }

    @Override
    public void eliminarPartido(Long id) {
        partidoDao.eliminarPartido(id);
    }

    @Override
    public Partido obtenerPartido(Long id) {
        return partidoDao.obetenerPartidoId(id);
    }

}
