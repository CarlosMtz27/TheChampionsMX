package mx.uacm.edu.championsmx.vista;

import mx.uacm.edu.championsmx.controlador.PanelEquiposController;
import mx.uacm.edu.championsmx.controlador.VistaPrincipalController;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.vista.componentes.PanelEquipos;
import mx.uacm.edu.championsmx.vista.componentes.PanelGoleadores;
import mx.uacm.edu.championsmx.vista.componentes.PanelPartidos;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import mx.uacm.edu.championsmx.vista.componentes.PanelEncabezado;

public class VistaPrincipal extends JFrame {
    private PanelGoleadores panelGoleadores;
    private PanelPartidos panelPartidos;
    private PanelEquipos panelEquipos;

    private CardLayout cardLayout;
    private JPanel panelContenido;

    // El panel de encabezado ahora es un solo componente
    private PanelEncabezado panelEncabezado;

    public VistaPrincipal() {
        setTitle("Liga MX - Temporada 2025");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // 1. Crear el panel de encabezado
        panelEncabezado = new PanelEncabezado();
        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);

        // 2. Configurar el contenido central
        configurarPanelesContenido();
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        add(panelPrincipal);

        // Iniciar en la sección de partidos
        panelEncabezado.getPanelNavegacion().setBotonActivo("PARTIDOS");
    }

    private void configurarPanelesContenido() {
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);

        panelPartidos = new PanelPartidos();
        panelContenido.add(panelPartidos, "PARTIDOS");

        panelGoleadores = new PanelGoleadores();
        panelContenido.add(panelGoleadores, "CLASIFICACION");

        panelEquipos = new PanelEquipos();
        panelContenido.add(panelEquipos, "EQUIPOS");
    }
    public void mostrarPanel(String nombrePanel) {
        if (cardLayout != null && panelContenido != null) {
            cardLayout.show(panelContenido, nombrePanel);
        }
    }

    // Getters para el controlador principal (ahora más limpios)
    public JButton getBtnNuevoPartido() { return panelEncabezado.getBtnNuevo(); }
    public PanelPartidos getPanelPartidos() { return panelPartidos; }
    public PanelGoleadores getVistaGoleadoresPanel() { return panelGoleadores; }
    public PanelEquipos getPanelEquipos() { return panelEquipos; }
    public PanelEncabezado getPanelEncabezado() {
        return panelEncabezado;
    }
}