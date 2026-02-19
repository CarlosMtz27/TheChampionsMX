package mx.uacm.edu.championsmx.dao;

import mx.uacm.edu.championsmx.modelo.Gol;

import java.util.List;

//Interface que agrega los metodos con los que se va a acceder a la base de datos
public interface IGolDao {
    List<Object[]> obtenerGoleadores(int top);
    void agregarGol(Gol gol);

}
