package mx.uacm.edu.championsmx.modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Jugador> jugadores = new ArrayList<>();

    // Relación con Partidos como local
    @OneToMany(mappedBy = "equipoLocal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Partido> partidosLocales;

    // Relación con Partidos como visitante
    @OneToMany(mappedBy = "equipoVisitante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Partido> partidosVisitantes;

    public Equipo() {}

    public Equipo( String nombre) {
        this.nombre = nombre;
    }

    public void agregarJugador(Jugador jugador){
        jugadores.add(jugador);
        jugador.setEquipo(this);
    }

    public void eliminarJugador(Jugador jugador){
        jugadores.remove(jugador);
        jugador.setEquipo(null);
    }
    public Long getId() {return id;}
    public List<Jugador> getJugadores() {return jugadores;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public List<Partido> getPartidosLocales() {
        return partidosLocales;
    }

    public void setPartidosLocales(List<Partido> partidosLocales) {
        this.partidosLocales = partidosLocales;
    }

    public List<Partido> getPartidosVisitantes() {
        return partidosVisitantes;
    }

    public void setPartidosVisitantes(List<Partido> partidosVisitantes) {
        this.partidosVisitantes = partidosVisitantes;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
