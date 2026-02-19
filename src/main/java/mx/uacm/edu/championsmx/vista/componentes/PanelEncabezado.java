package mx.uacm.edu.championsmx.vista.componentes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PanelEncabezado extends JPanel {

    private final PanelNavegacion panelNavegacion;
    private final JButton btnNuevo;

    public PanelEncabezado() {
        super(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(15, 20, 15, 20));

        // --- Oeste: Título y Logo ---
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTitulo.setBackground(Color.WHITE);
        JLabel lblLogo = new JLabel("🏆"); // Emoji para el logo
        lblLogo.setFont(new Font("Arial", Font.BOLD, 26));
        JLabel lblTitulo = new JLabel("Champions MX");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(44, 62, 143));
        panelTitulo.add(lblLogo);
        panelTitulo.add(lblTitulo);
        add(panelTitulo, BorderLayout.WEST);

        // --- Centro: Navegación ---
        panelNavegacion = new PanelNavegacion();
        panelNavegacion.agregarBoton("Partidos", "PARTIDOS");
        panelNavegacion.agregarBoton("Goleadores", "CLASIFICACION");
        panelNavegacion.agregarBoton("Equipos", "EQUIPOS");
        add(panelNavegacion, BorderLayout.CENTER);

        // --- Sur: Botón de Nuevo Partido ---
        // Se coloca en un panel para que no ocupe todo el ancho
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelSur.setBackground(Color.WHITE);
        btnNuevo = new JButton("➕ Nuevo Partido");
        btnNuevo.setBackground(new Color(44, 62, 143));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setFocusPainted(false);
        btnNuevo.setBorderPainted(false);
        btnNuevo.setPreferredSize(new Dimension(150, 35));
        panelSur.add(btnNuevo);
        add(panelSur, BorderLayout.SOUTH);
    }

    // Getters para que la VistaPrincipal pueda acceder a ellos
    public PanelNavegacion getPanelNavegacion() {
        return panelNavegacion;
    }

    public JButton getBtnNuevo() {
        return btnNuevo;
    }
}