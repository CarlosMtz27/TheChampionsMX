import mx.uacm.edu.championsmx.modelo.*;
import mx.uacm.edu.championsmx.servicio.*;
import mx.uacm.edu.championsmx.util.JPAUtils;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class ServiciosTest {
    public static void main(String[] args) {

        // Servicios
       /* EquipoServiceImplement equipoService = new EquipoServiceImplement();
        PosicionServicesImpl posicionService = new PosicionServicesImpl();
        JugadorServicesImpl jugadorService = new JugadorServicesImpl();
        PartidoServiceImplement partidoService = new PartidoServiceImplement(
                new mx.uacm.edu.championsmx.dao.PartidoDaoImplement(
                        new JPAUtils().getEntityManager()
                )
        );
        GolServiceImplement golService = new GolServiceImplement(
                new mx.uacm.edu.championsmx.dao.GolDaoImplement(
                        new JPAUtils().getEntityManager()
                )
        );try {
            // ====== Equipos ======
            Equipo barcelona = new Equipo();
            barcelona.setNombre("FC Barcelona");
            equipoService.crearEquipo(barcelona);

            Equipo madrid = new Equipo();
            madrid.setNombre("Real Madrid");
            equipoService.crearEquipo(madrid);

            Equipo bayern = new Equipo();
            bayern.setNombre("Bayern Múnich");
            equipoService.crearEquipo(bayern);

            Equipo city = new Equipo();
            city.setNombre("Manchester City");
            equipoService.crearEquipo(city);

            System.out.println("Equipos creados correctamente.");

            // ====== Posiciones ======
            Posicion delantero = new Posicion();
            delantero.setNombre("Delantero");
            posicionService.guardarPosicion(delantero);

            Posicion portero = new Posicion();
            portero.setNombre("Portero");
            posicionService.guardarPosicion(portero);

            System.out.println("Posiciones creadas correctamente.");

            // ====== Jugadores ======
            Jugador jugador1 = new Jugador();
            jugador1.setNombre("Robert Lewandowski");
            jugador1.setEquipo(barcelona);
            jugador1.setPosicion(delantero);
            jugador1.setFechaNacimiento(Date.valueOf(LocalDate.of(1988, 8, 21)));
            jugadorService.guardarJugador(jugador1);

            Jugador jugador2 = new Jugador();
            jugador2.setNombre("Thibaut Courtois");
            jugador2.setEquipo(madrid);
            jugador2.setPosicion(portero);
            jugador2.setFechaNacimiento(Date.valueOf(LocalDate.of(1992, 5, 11)));
            jugadorService.guardarJugador(jugador2);

            System.out.println("Jugadores creados correctamente.");

            // ====== Partidos ======
            Partido partido1 = new Partido();
            partido1.setEquipoLocal(barcelona);
            partido1.setEquipoVisitante(madrid);
            partido1.setFecha(LocalDate.now());
            partido1.setGolesLocal(2);
            partido1.setGolesVisitante(1);
            partidoService.crearPartido(partido1);

            System.out.println("Partido creado correctamente.");

            // ====== Goles ======
            Gol gol1 = new Gol();
            gol1.setJugador(jugador1);
            gol1.setPartido(partido1);
            gol1.setMinuto(23);
            golService.agregarGol(gol1);

            Gol gol2 = new Gol();
            gol2.setJugador(jugador1);
            gol2.setPartido(partido1);
            gol2.setMinuto(45);
            golService.agregarGol(gol2);

            System.out.println("Goles agregados correctamente.");

            // ====== Listados ======
            System.out.println("\nEquipos en BD:");
            List<Equipo> equipos = equipoService.getEquipos();
            equipos.forEach(e -> System.out.println(e.getId() + " - " + e.getNombre()));

            System.out.println("\nJugadores en BD:");
            jugadorService.listarTodosLosJugadores().forEach(j ->
                    System.out.println(j.getId() + " - " + j.getNombre() + " - " + j.getEquipo().getNombre()));

            System.out.println("\nPartidos en BD:");
            partidoService.listarPartido().forEach(p ->
                    System.out.println(p.getId() + " - " + p.getEquipoLocal().getNombre() + " vs " +
                            p.getEquipoVisitante().getNombre() + " (" + p.getGolesLocal() + "-" + p.getGolesVisitante() + ")"));

            System.out.println("\nTop goleadores:");
            golService.obtenerTopGoleadores(10).forEach(g ->
                    System.out.println(g[0] + " - " + g[1]));

        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
            System.out.println("Transacción revertida.");
        }*/
    }
}
