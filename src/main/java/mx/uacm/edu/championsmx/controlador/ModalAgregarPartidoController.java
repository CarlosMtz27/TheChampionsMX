package mx.uacm.edu.championsmx.controlador;

import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.modelo.Gol;
import mx.uacm.edu.championsmx.modelo.Jugador;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.servicio.EquipoServiceImplement;
import mx.uacm.edu.championsmx.servicio.PartidoServiceImplement;
import mx.uacm.edu.championsmx.vista.modales.ModalAgregarPartido;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ModalAgregarPartidoController {

    private final ModalAgregarPartido modal;
    private final EquipoServiceImplement equipoService;
    private final PartidoServiceImplement partidoService; // Servicio para guardar el partido

    public ModalAgregarPartidoController(ModalAgregarPartido modal) {
        this.modal = modal;
        this.equipoService = new EquipoServiceImplement();
        this.partidoService = new PartidoServiceImplement(); // Inicializamos el servicio de partidos
        inicializar();
    }

    private void inicializar() {
        // Llenar combobox de equipos
        List<Equipo> equipos = equipoService.getEquipos();
        for (Equipo e : equipos) {
            modal.getCbEquipoLocal().addItem(e.getNombre());
            modal.getCbEquipoVisitante().addItem(e.getNombre());
        }

        // Seleccionar automáticamente el primer equipo
        if (!equipos.isEmpty()) {
            modal.getCbEquipoLocal().setSelectedIndex(0);
            modal.getCbEquipoVisitante().setSelectedIndex(1 < equipos.size() ? 1 : 0); // Evita seleccionar el mismo equipo si es posible

            // Llenar combobox de jugadores desde el primer equipo
            actualizarJugadoresLocal((String) modal.getCbEquipoLocal().getSelectedItem());
            actualizarJugadoresVisitante((String) modal.getCbEquipoVisitante().getSelectedItem());
        }

        // Listeners para actualizar jugadores al cambiar equipo
        modal.getCbEquipoLocal().addActionListener(e -> actualizarJugadoresLocal((String) modal.getCbEquipoLocal().getSelectedItem()));
        modal.getCbEquipoVisitante().addActionListener(e -> actualizarJugadoresVisitante((String) modal.getCbEquipoVisitante().getSelectedItem()));


        // Listener para el botón de guardar
        modal.getBtnGuardar().addActionListener(e -> guardarPartido());

    }

    private void guardarPartido() {
        try {
            String nombreLocal = modal.getEquipoLocal();
            String nombreVisitante = modal.getEquipoVisitante();

            if (nombreLocal.equals(nombreVisitante)) {
                JOptionPane.showMessageDialog(modal, "El equipo local y visitante no pueden ser el mismo.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int golesLocal = modal.getGolesLocal();
            int golesVisitante = modal.getGolesVisitante();
            List<String> golesRegistrados = modal.getGolesRegistrados();

            long golesLocalContados = golesRegistrados.stream().filter(g -> g.startsWith("Local")).count();
            long golesVisitanteContados = golesRegistrados.stream().filter(g -> g.startsWith("Visitante")).count();

            if (golesLocal != golesLocalContados || golesVisitante != golesVisitanteContados) {
                JOptionPane.showMessageDialog(modal, "El número de goles registrados no coincide con el marcador final.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            //Obtener entidades de Equipo
            Equipo equipoLocal = equipoService.getEquipo(nombreLocal);
            Equipo equipoVisitante = equipoService.getEquipo(nombreVisitante);

            //Crear y configurar la entidad Partido
            Partido nuevoPartido = new Partido();
            nuevoPartido.setEquipoLocal(equipoLocal);
            nuevoPartido.setEquipoVisitante(equipoVisitante);
            nuevoPartido.setGolesLocal(golesLocal);
            nuevoPartido.setGolesVisitante(golesVisitante);
            nuevoPartido.setFecha(LocalDate.now());

            //Crear las entidades Gol a partir de la lista
            List<Gol> listaGoles = new ArrayList<>();
            for (String golInfo : golesRegistrados) {
                String[] partes = golInfo.split(" - ");
                boolean esLocal = partes[0].equals("Local");
                String jugadorYMinuto = partes[1];

                String nombreJugador = jugadorYMinuto.substring(0, jugadorYMinuto.indexOf(" ⚽"));
                int minuto = Integer.parseInt(jugadorYMinuto.substring(jugadorYMinuto.indexOf("(") + 1, jugadorYMinuto.indexOf("')")));

                // Encontrar al jugador en el equipo correspondiente
                Equipo equipoDelGol = esLocal ? equipoLocal : equipoVisitante;
                Optional<Jugador> jugadorOptional = equipoDelGol.getJugadores().stream()
                        .filter(j -> j.getNombre().equals(nombreJugador))
                        .findFirst();

                if (jugadorOptional.isPresent()) {
                    Jugador jugadorAnotador = jugadorOptional.get();
                    Gol nuevoGol = new Gol(minuto, nuevoPartido, jugadorAnotador);
                    listaGoles.add(nuevoGol);
                } else {
                    // Manejo de error si no se encuentra el jugador
                    JOptionPane.showMessageDialog(modal, "No se encontró al jugador: " + nombreJugador, "Error Interno", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            nuevoPartido.setGoles(listaGoles);

            // Persistir el partido
            partidoService.crearPartido(nuevoPartido);

            JOptionPane.showMessageDialog(modal, "¡Partido guardado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            modal.dispose(); // Cerrar la ventana modal

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(modal, "Por favor, introduce un número válido en los campos de goles.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(modal, "Ocurrió un error al guardar el partido: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    // Métodos auxiliares
    private void actualizarJugadoresLocal(String nombreEquipo) {
        Equipo equipo = equipoService.getEquipo(nombreEquipo);
        if (equipo != null) {
            List<String> nombres = equipo.getJugadores().stream()
                    .map(Jugador::getNombre)
                    .collect(Collectors.toList());
            modal.setJugadoresLocal(nombres);
        }
    }

    private void actualizarJugadoresVisitante(String nombreEquipo) {
        Equipo equipo = equipoService.getEquipo(nombreEquipo);
        if (equipo != null) {
            List<String> nombres = equipo.getJugadores().stream()
                    .map(Jugador::getNombre)
                    .collect(Collectors.toList());
            modal.setJugadoresVisitante(nombres);
        }
    }
}