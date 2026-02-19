package mx.uacm.edu.championsmx.servicio;

import mx.uacm.edu.championsmx.modelo.Gol;

import java.util.List;

public interface GolService {
    public List<Object[]> obtenerTopGoleadores(int top);
    public void agregarGol(Gol gol);
}
