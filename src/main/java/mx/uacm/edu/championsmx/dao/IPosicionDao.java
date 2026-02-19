package mx.uacm.edu.championsmx.dao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import mx.uacm.edu.championsmx.modelo.Posicion;

import java.util.List;

public interface IPosicionDao {
    void guardar(Posicion posicion);
    void actualizar(Posicion posicion);
    void eliminar(Long id);
    Posicion buscarPorId(Long id);
    List<Posicion> listarTodos();
}
