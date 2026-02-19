package mx.uacm.edu.championsmx.vista.modales;

import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.modelo.Gol;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ModalDetallesPartido extends JDialog {

    private JLabel lblEquipos;
    private JLabel lblMarcador;
    private JLabel lblFecha;
    private JTextArea txtGoles;

    public ModalDetallesPartido(Frame owner) {
        super(owner, "Detalles del Partido", true);
        setSize(500, 400);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(owner);

        // Panel superior: equipos, marcador y fecha
        JPanel panelSuperior = new JPanel(new GridLayout(3, 1));
        lblEquipos = new JLabel("", SwingConstants.CENTER);
        lblEquipos.setFont(new Font("Arial", Font.BOLD, 16));
        lblMarcador = new JLabel("", SwingConstants.CENTER);
        lblMarcador.setFont(new Font("Arial", Font.BOLD, 20));
        lblFecha = new JLabel("", SwingConstants.CENTER);
        lblFecha.setFont(new Font("Arial", Font.ITALIC, 12));

        panelSuperior.add(lblEquipos);
        panelSuperior.add(lblMarcador);
        panelSuperior.add(lblFecha);

        add(panelSuperior, BorderLayout.NORTH);

        // Panel central: lista de goles
        txtGoles = new JTextArea();
        txtGoles.setEditable(false);
        txtGoles.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollGoles = new JScrollPane(txtGoles);
        scrollGoles.setBorder(BorderFactory.createTitledBorder("Goles"));
        add(scrollGoles, BorderLayout.CENTER);

        // Botón cerrar
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar, BorderLayout.SOUTH);
    }


    public void setDatosPartido(Partido partido) {
        if (partido == null) return;

        // Equipos
        String equipoLocal = partido.getEquipoLocal() != null ? partido.getEquipoLocal().getNombre() : "Equipo Desconocido";
        String equipoVisitante = partido.getEquipoVisitante() != null ? partido.getEquipoVisitante().getNombre() : "Equipo Desconocido";
        lblEquipos.setText(equipoLocal + " vs " + equipoVisitante);

        // Marcador
        lblMarcador.setText(partido.getGolesLocal() + " - " + partido.getGolesVisitante());

        // Fecha
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        lblFecha.setText("Fecha: " + (partido.getFecha() != null ? partido.getFecha().format(formatter) : "Desconocida"));

        // Goles
        StringBuilder sb = new StringBuilder();
        List<Gol> goles = partido.getGoles();
        if (goles != null && !goles.isEmpty()) {
            goles.forEach(g -> {
                String jugador = g.getJugador() != null ? g.getJugador().getNombre() : "Jugador Desconocido";
                String equipo = (g.getJugador() != null && g.getJugador().getEquipo() != null) ? g.getJugador().getEquipo().getNombre() : "Equipo Desconocido";
                sb.append(g.getMinuto()).append("' - ").append(jugador).append(" (").append(equipo).append(")\n");
            });
        } else {
            sb.append("No hay goles registrados.");
        }
        txtGoles.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ModalDetallesPartido modal = new ModalDetallesPartido(null);
            modal.setVisible(true);
        });
    }
}
