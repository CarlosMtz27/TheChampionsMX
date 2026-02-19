package mx.uacm.edu.championsmx.vista.componentes;

import mx.uacm.edu.championsmx.controlador.VistaPrincipalController;
import mx.uacm.edu.championsmx.modelo.Partido;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelPartidos extends JPanel {
    private final JPanel contenedor;

    public PanelPartidos() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBackground(Color.WHITE);
        contenedor.setBorder(new EmptyBorder(15, 20, 15, 20));

        JScrollPane scroll = new JScrollPane(contenedor);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    public void mostrarPartidos(List<Partido> partidos, VistaPrincipalController controller) {
        contenedor.removeAll();

        if (partidos == null || partidos.isEmpty()) {
            JLabel lblVacio = new JLabel("No hay partidos registrados.", SwingConstants.CENTER);
            lblVacio.setFont(new Font("Arial", Font.ITALIC, 14));
            contenedor.add(lblVacio);
        } else {
            for (Partido partido : partidos) {
                contenedor.add(crearPanelPartido(partido, controller));
                contenedor.add(Box.createVerticalStrut(10));
            }
        }

        contenedor.revalidate();
        contenedor.repaint();
    }

    private JPanel crearPanelPartido(Partido partido, VistaPrincipalController controller) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(250, 250, 250));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JPanel panelCentro = new JPanel(new GridLayout(1, 3));
        panelCentro.setBackground(new Color(250, 250, 250));

        String local = partido.getEquipoLocal() != null ? partido.getEquipoLocal().getNombre() : "N/A";
        String visitante = partido.getEquipoVisitante() != null ? partido.getEquipoVisitante().getNombre() : "N/A";
        String marcador = partido.getGolesLocal() + " - " + partido.getGolesVisitante();

        JLabel lblLocal = new JLabel(local, SwingConstants.RIGHT);
        JLabel lblMarcador = new JLabel(marcador, SwingConstants.CENTER);
        JLabel lblVisitante = new JLabel(visitante, SwingConstants.LEFT);

        lblLocal.setFont(new Font("Arial", Font.BOLD, 16));
        lblMarcador.setFont(new Font("Arial", Font.BOLD, 18));
        lblVisitante.setFont(new Font("Arial", Font.BOLD, 16));

        panelCentro.add(lblLocal);
        panelCentro.add(lblMarcador);
        panelCentro.add(lblVisitante);

        JPanel panelDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelDerecha.setBackground(new Color(250, 250, 250));

        JButton btnDetalles = new JButton("Detalles");
        JButton btnEliminar = new JButton("Eliminar");

        btnDetalles.setBackground(new Color(44, 62, 143));
        btnDetalles.setForeground(Color.WHITE);
        btnDetalles.setFocusPainted(false);

        btnEliminar.setBackground(new Color(200, 50, 50));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);

        btnDetalles.addActionListener(e -> controller.mostrarDetalles(partido));
        btnEliminar.addActionListener(e -> controller.eliminarPartido(partido));

        panelDerecha.add(btnDetalles);
        panelDerecha.add(btnEliminar);

        panel.add(panelCentro, BorderLayout.CENTER);
        panel.add(panelDerecha, BorderLayout.EAST);

        return panel;
    }
}