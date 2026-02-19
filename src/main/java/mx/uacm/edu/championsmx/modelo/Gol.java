package mx.uacm.edu.championsmx.modelo;

import jakarta.persistence.*;
import mx.uacm.edu.championsmx.modelo.Jugador;
import mx.uacm.edu.championsmx.modelo.Partido;

@Entity
@Table(name = "goles")

public class Gol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    private int minuto;

    @ManyToOne
    @JoinColumn(name = "partido_id", nullable = false)
    private Partido partido;

    @ManyToOne
    @JoinColumn(name = "jugador_id", nullable = false)
    private Jugador jugador;

    public Gol(){

    }

    public Gol(int minuto, Partido partido, Jugador jugador){
        this.minuto = minuto;
        this.partido = partido;
        this.jugador = jugador;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public int getMinuto() {
        return minuto;
    }
    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }
    public Partido getPartido() {
        return partido;
    }
    public void setPartido(Partido partido) {
        this.partido = partido;
    }
    public Jugador getJugador() {
        return jugador;
    }
    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }


}
