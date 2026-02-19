package mx.uacm.edu.championsmx.controlador;

import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.servicio.EquipoServiceImplement;
import mx.uacm.edu.championsmx.servicio.JugadorServicesImpl;
import mx.uacm.edu.championsmx.servicio.PosicionServicesImpl;
import mx.uacm.edu.championsmx.vista.modales.VistaPlantillaModal;
import mx.uacm.edu.championsmx.modelo.Jugador;
import mx.uacm.edu.championsmx.modelo.Posicion;

import javax.swing.*;
import java.sql.Date;
import java.util.List;

public class ControladorPlantilla {
    private final VistaPlantillaModal vista;
    private final JugadorServicesImpl jugadorServicio;
    private final PosicionServicesImpl posicionServicio;
    private final EquipoServiceImplement equipoServiceImplement;

    public ControladorPlantilla(VistaPlantillaModal vista, Long equipoId) {
        this.vista = vista;
        this.jugadorServicio = new JugadorServicesImpl();
        this.posicionServicio = new PosicionServicesImpl();
        this.equipoServiceImplement = new EquipoServiceImplement();

        cargarDatos();

        vista.getBtnGuardar().addActionListener(e -> guardarJugador());
        vista.getBtnEliminar().addActionListener(e -> eliminarJugador());
    }

    private void cargarDatos() {
        List<Jugador> jugadores = jugadorServicio.buscarJugadoresPorEquipo(vista.getEquipoId());
        List<Posicion> posiciones = posicionServicio.listarTodasLasPosiciones();

        vista.mostrarJugadores(jugadores);
        vista.cargarPosiciones(posiciones);
    }

    private void guardarJugador() {
        String nombre = vista.getTxtNombre().getText().trim();
        Posicion posicion = (Posicion) vista.getComboPosicion().getSelectedItem();
        Date fecha = vista.getFechaSeleccionada();

        if (nombre.isEmpty() || posicion == null || fecha == null) {
            JOptionPane.showMessageDialog(vista, "Completa todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int filaSeleccionada = vista.getTablaJugadores().getSelectedRow();

            Jugador jugador;
            if (filaSeleccionada >= 0) {
                // Editar
                Long id = (Long) vista.getTablaJugadores().getValueAt(filaSeleccionada, 0);
                jugador = jugadorServicio.buscarJugadorPorId(id);
            } else {
                // Nuevo
                jugador = new Jugador();
                // Asignamos el equipo al jugador
                Equipo equipo = equipoServiceImplement.getEquipo(Math.toIntExact(vista.getEquipoId()));
                jugador.setEquipo(equipo);

            }

            jugador.setNombre(nombre);
            jugador.setFechaNacimiento(fecha);
            jugador.setPosicion(posicion);

            jugadorServicio.guardarJugador(jugador);
            cargarDatos();
            limpiarFormulario();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(vista, "Formato de fecha inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarJugador() {
        int filaSeleccionada = vista.getTablaJugadores().getSelectedRow();
        if (filaSeleccionada >= 0) {
            Long id = (Long) vista.getTablaJugadores().getValueAt(filaSeleccionada, 0);
            int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar jugador?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                jugadorServicio.eliminarJugador(id);
                cargarDatos();
                limpiarFormulario();
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Selecciona un jugador para eliminar", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        vista.getTxtNombre().setText("");
        vista.getDatePicker().clear();
        vista.getComboPosicion().setSelectedIndex(-1);
        vista.getTablaJugadores().clearSelection();
    }
}
