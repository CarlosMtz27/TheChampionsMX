package mx.uacm.edu.championsmx.vista.componentes;

import mx.uacm.edu.championsmx.controlador.ControladorAgregarEquipo;
import mx.uacm.edu.championsmx.controlador.ControladorPlantilla;
import mx.uacm.edu.championsmx.controlador.VistaPrincipalController;
import mx.uacm.edu.championsmx.modelo.Equipo;
import mx.uacm.edu.championsmx.modelo.Partido;
import mx.uacm.edu.championsmx.vista.modales.ModalAgregarEquipo;
import mx.uacm.edu.championsmx.vista.modales.VistaPlantillaModal;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PanelEquipos extends JPanel{
    private final JPanel panelLista;
    private final JButton btnAgregarEquipo;
    private  JButton btnVerPlantilla;

    public PanelEquipos() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(15, 20, 15, 20));

        // Título
        JLabel titulo = new JLabel("Lista de Equipos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        // Panel superior para botón
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelSuperior.setBackground(Color.WHITE);

        btnAgregarEquipo = new JButton("➕ Agregar Equipo");
        btnAgregarEquipo.setBackground(new Color(44, 62, 143));
        btnAgregarEquipo.setForeground(Color.WHITE);
        btnAgregarEquipo.setFocusPainted(false);
        btnAgregarEquipo.setBorderPainted(false);
        btnAgregarEquipo.setPreferredSize(new Dimension(160, 30));

        panelSuperior.add(btnAgregarEquipo);
        add(panelSuperior, BorderLayout.SOUTH);

        // Panel de lista de equipos
        panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelLista);
        scroll.setBorder(null);

        add(scroll, BorderLayout.CENTER);

        btnAgregarEquipo.addActionListener(e -> {
            ModalAgregarEquipo modal = new ModalAgregarEquipo();
            new ControladorAgregarEquipo(modal, this);
            modal.setVisible(true);
        });

    }

    public void mostrarEquipos(List<Equipo> equipos) {
        panelLista.removeAll();

        if (equipos == null || equipos.isEmpty()) {
            JLabel lblVacio = new JLabel("No hay equipos registrados.", SwingConstants.CENTER);
            lblVacio.setFont(new Font("Arial", Font.ITALIC, 14));
            panelLista.add(lblVacio);
        } else {
            for (Equipo equipo : equipos) {
                JPanel panel = new JPanel(new BorderLayout());
                panel.setBackground(new Color(240, 240, 240));
                panel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200)),
                        new EmptyBorder(10, 15, 10, 15)
                ));

                JLabel lblNombre = new JLabel(equipo.getNombre());
                lblNombre.setFont(new Font("Arial", Font.BOLD, 16));

                JButton btnVerPlantilla = new JButton("Ver plantilla");
                btnVerPlantilla.setBackground(new Color(52, 152, 219));
                btnVerPlantilla.setForeground(Color.WHITE);
                btnVerPlantilla.setFocusPainted(false);
                btnVerPlantilla.setPreferredSize(new Dimension(130, 30));

                // Acción del botón
                btnVerPlantilla.addActionListener(e -> {
                    VistaPlantillaModal modal = new VistaPlantillaModal((equipo.getId()));
                    new ControladorPlantilla(modal, equipo.getId());
                    modal.setVisible(true);
                });

                panel.add(lblNombre, BorderLayout.CENTER);
                panel.add(btnVerPlantilla, BorderLayout.EAST);

                panelLista.add(panel);
                panelLista.add(Box.createVerticalStrut(5));
            }
        }
        panelLista.revalidate();
        panelLista.repaint();
    }

    public JButton getBtnAgregarEquipo() {
        return btnAgregarEquipo;
    }
    public JPanel getPanelLista() {
        return panelLista;
    }
    public JButton getBtnVerPlantilla() {
        return btnVerPlantilla;
    }
    public void setBtnVerPlantilla(JButton btnVerPlantilla) {
        this.btnVerPlantilla = btnVerPlantilla;
    }
}
