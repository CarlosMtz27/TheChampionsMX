// Archivo modificado: VistaPrincipalController.java
package mx.uacm.edu.championsmx.controlador;

import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.modelo.Gol;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.servicio.EquipoServiceImplement;
import mx.uacm.edu.championsmx.servicio.GolServiceImplement;
import mx.uacm.edu.championsmx.servicio.PartidoService;
import mx.uacm.edu.championsmx.vista.VistaPrincipal;
import mx.uacm.edu.championsmx.vista.modales.ModalAgregarPartido;

import javax.swing.*;
import java.util.List;

public class VistaPrincipalController {
    private final VistaPrincipal vista;
    private final PartidoService partidoService;
    private final GolServiceImplement golService;
    private final EquipoServiceImplement  equipoService;


    public VistaPrincipalController(VistaPrincipal vista, PartidoService partidoService) {
        this.vista = vista;
        this.partidoService = partidoService;
        this.golService = new GolServiceImplement();
        this.equipoService = new EquipoServiceImplement();
        inicializar();
    }

    private void inicializar() {
        // Carga los datos iniciales para la primera vista que se muestra
        cargarPartidos();
        cargarGoleadores();


        vista.getPanelEncabezado().getPanelNavegacion().setOnBotonSeleccionado(nombrePanel -> {
            // El controlador decide qué datos cargar basado en la sección seleccionada.
            // La vista ya se encargó de mostrar el panel correcto y cambiar el estilo del botón.
            System.out.println("Botón presionado. Se debe mostrar el panel: " + nombrePanel);
            vista.mostrarPanel(nombrePanel);
            switch (nombrePanel) {
                case "PARTIDOS":
                    cargarPartidos();
                    break;
                case "CLASIFICACION":

                    cargarGoleadores();
                    break;
                case "EQUIPOS":
                    cargarEquipos();
                    System.out.println("Sección de equipos seleccionada.");
                    break;
            }
        });

        vista.getBtnNuevoPartido().addActionListener(e -> {
            ModalAgregarPartido modalAgregarPartido = new ModalAgregarPartido(vista);
            ModalAgregarPartidoController modalController = new ModalAgregarPartidoController(modalAgregarPartido);
            modalAgregarPartido.setVisible(true);
        });
    }

    private void cargarEquipos() {
        List<Equipo> equipos = equipoService.getEquipos();
        vista.getPanelEquipos().mostrarEquipos(equipos);
    }

    public void actualizarDatos() {
        cargarPartidos();
        cargarGoleadores();
    }

    private void cargarPartidos() {
        List<Partido> partidos = partidoService.listarPartido();
        vista.getPanelPartidos().mostrarPartidos(partidos, this);
    }

    private void cargarGoleadores() {
        List<Object[]> topGoleadores = golService.obtenerTopGoleadores(5);
        vista.getVistaGoleadoresPanel().mostrarGoleadores(topGoleadores);
    }


    public void eliminarPartido(Partido p) {
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar partido?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            partidoService.eliminarPartido(p.getId());
            actualizarDatos();
        }
    }

    public void mostrarDetalles(Partido p) {
        if (p == null) return;
        StringBuilder mensaje = new StringBuilder();

        mensaje.append("Partido: ")
                .append(p.getEquipoLocal() != null ? p.getEquipoLocal().getNombre() : "N/A")
                .append(" ")
                .append(p.getGolesLocal())
                .append(" - ")
                .append(p.getGolesVisitante())
                .append(" ")
                .append(p.getEquipoVisitante() != null ? p.getEquipoVisitante().getNombre() : "N/A")
                .append("\n");

        if (p.getFecha() != null) {
            mensaje.append("Fecha: ").append(p.getFecha().toString()).append("\n\n");
        }

        List<Gol> goles = p.getGoles();
        List<String> golesLocal = new java.util.ArrayList<>();
        List<String> golesVisitante = new java.util.ArrayList<>();

        if (goles != null) {
            for (Gol g : goles) {
                String jugador = g.getJugador() != null ? g.getJugador().getNombre() : "Desconocido";
                String textoGol = jugador + " (" + g.getMinuto() + "')";
                if (g.getJugador() != null && g.getJugador().getEquipo() != null &&
                        g.getJugador().getEquipo().equals(p.getEquipoLocal())) {
                    golesLocal.add(textoGol);
                } else {
                    golesVisitante.add(textoGol);
                }
            }
        }

        int maxFilas = Math.max(golesLocal.size(), golesVisitante.size());
        mensaje.append(String.format("%-30s %30s\n", "Local", "Visitante"));
        mensaje.append("------------------------------------------------------------\n");
        for (int i = 0; i < maxFilas; i++) {
            String golLocal = i < golesLocal.size() ? golesLocal.get(i) : "";
            String golVisitante = i < golesVisitante.size() ? golesVisitante.get(i) : "";
            mensaje.append(String.format("%-30s %30s\n", golLocal, golVisitante));
        }
        JOptionPane.showMessageDialog(null, new JTextArea(mensaje.toString()), "Detalles del partido", JOptionPane.INFORMATION_MESSAGE);
    }
}