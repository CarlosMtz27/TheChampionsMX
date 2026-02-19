package mx.uacm.edu.championsmx.vista.modales;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Collections;

public class ModalAgregarPartido extends JDialog {

    private JComboBox<String> cbEquipoLocal;
    private JComboBox<String> cbEquipoVisitante;
    private JTextField txtGolesLocal;
    private JTextField txtGolesVisitante;

    private JComboBox<String> cbJugadoresLocal;
    private JTextField txtMinutoLocal;
    private JButton btnAgregarGolLocal;

    private JComboBox<String> cbJugadoresVisitante;
    private JTextField txtMinutoVisitante;
    private JButton btnAgregarGolVisitante;

    private DefaultListModel<String> modeloGoles;
    private JList<String> listaGoles;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private int golesRegistradosLocal = 0;
    private int golesRegistradosVisitante = 0;

    public ModalAgregarPartido(JFrame parent) {
        super(parent, "Agregar Nuevo Partido", true);
        inicializarComponentes();
        setLocationRelativeTo(parent);
    }

    private void inicializarComponentes() {
        setSize(550, 550);
        setLayout(new BorderLayout(10, 10));

        // Panel de equipos y marcador
        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        cbEquipoLocal = new JComboBox<>();
        cbEquipoVisitante = new JComboBox<>();
        txtGolesLocal = new JTextField();
        txtGolesVisitante = new JTextField();

        panelCampos.add(new JLabel("Equipo Local:"));
        panelCampos.add(cbEquipoLocal);
        panelCampos.add(new JLabel("Equipo Visitante:"));
        panelCampos.add(cbEquipoVisitante);
        panelCampos.add(new JLabel("Goles Local:"));
        panelCampos.add(txtGolesLocal);
        panelCampos.add(new JLabel("Goles Visitante:"));
        panelCampos.add(txtGolesVisitante);

        add(panelCampos, BorderLayout.NORTH);

        // Panel de goles
        JPanel panelGoles = new JPanel(new GridLayout(2, 1, 10, 10));
        panelGoles.setBorder(BorderFactory.createTitledBorder("Registrar Goles"));

        // Local
        JPanel panelLocal = new JPanel(new FlowLayout());
        cbJugadoresLocal = new JComboBox<>();
        txtMinutoLocal = new JTextField(5);
        btnAgregarGolLocal = new JButton("⚽ Agregar Gol Local");
        panelLocal.add(new JLabel("Jugador Local:"));
        panelLocal.add(cbJugadoresLocal);
        panelLocal.add(new JLabel("Min:"));
        panelLocal.add(txtMinutoLocal);
        panelLocal.add(btnAgregarGolLocal);

        // Visitante
        JPanel panelVisitante = new JPanel(new FlowLayout());
        cbJugadoresVisitante = new JComboBox<>();
        txtMinutoVisitante = new JTextField(5);
        btnAgregarGolVisitante = new JButton("⚽ Agregar Gol Visitante");
        panelVisitante.add(new JLabel("Jugador Visitante:"));
        panelVisitante.add(cbJugadoresVisitante);
        panelVisitante.add(new JLabel("Min:"));
        panelVisitante.add(txtMinutoVisitante);
        panelVisitante.add(btnAgregarGolVisitante);

        panelGoles.add(panelLocal);
        panelGoles.add(panelVisitante);

        add(panelGoles, BorderLayout.CENTER);

        // Lista de goles
        modeloGoles = new DefaultListModel<>();
        listaGoles = new JList<>(modeloGoles);
        JScrollPane scrollGoles = new JScrollPane(listaGoles);
        scrollGoles.setBorder(BorderFactory.createTitledBorder("Goles Registrados"));
        add(scrollGoles, BorderLayout.EAST);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnGuardar = new JButton("Guardar Partido");
        btnCancelar = new JButton("Cancelar");

        btnGuardar.setBackground(new Color(44, 62, 143));
        btnGuardar.setForeground(Color.WHITE);
        btnCancelar.setBackground(new Color(200, 50, 50));
        btnCancelar.setForeground(Color.WHITE);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        // Listeners para agregar goles y cancelar
        btnAgregarGolLocal.addActionListener(e -> agregarGol(true));
        btnAgregarGolVisitante.addActionListener(e -> agregarGol(false));
        btnCancelar.addActionListener(e -> dispose());

    }

    // Métodos para llenar los combobox de jugadores directamente desde la lista
    public void setJugadoresLocal(List<String> jugadores) {
        cbJugadoresLocal.removeAllItems();
        if (jugadores != null) {
            for (String j : jugadores) {
                cbJugadoresLocal.addItem(j);
                System.out.println("Agregado al ComboBox Local: " + j);
            }
        }
    }

    public void setJugadoresVisitante(List<String> jugadores) {
        cbJugadoresVisitante.removeAllItems();
        if (jugadores != null) {
            for (String j : jugadores) {
                cbJugadoresVisitante.addItem(j);
                System.out.println("Agregado al ComboBox Visitante: " + j);
            }
        }
    }

    private void agregarGol(boolean esLocal) {
        try {
            int golesMaxLocal = Integer.parseInt(txtGolesLocal.getText().trim());
            int golesMaxVisitante = Integer.parseInt(txtGolesVisitante.getText().trim());

            if (esLocal) {
                if (golesRegistradosLocal >= golesMaxLocal) {
                    JOptionPane.showMessageDialog(this, "Ya registraste todos los goles del equipo local");
                    return;
                }
                String jugador = (String) cbJugadoresLocal.getSelectedItem();
                String minuto = txtMinutoLocal.getText().trim();
                if (jugador != null && !minuto.isEmpty()) {
                    modeloGoles.addElement("Local - " + jugador + " ⚽ (" + minuto + "')");
                    golesRegistradosLocal++;
                    txtMinutoLocal.setText("");
                }
            } else {
                if (golesRegistradosVisitante >= golesMaxVisitante) {
                    JOptionPane.showMessageDialog(this, "Ya registraste todos los goles del equipo visitante");
                    return;
                }
                String jugador = (String) cbJugadoresVisitante.getSelectedItem();
                String minuto = txtMinutoVisitante.getText().trim();
                if (jugador != null && !minuto.isEmpty()) {
                    modeloGoles.addElement("Visitante - " + jugador + " ⚽ (" + minuto + "')");
                    golesRegistradosVisitante++;
                    txtMinutoVisitante.setText("");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debes ingresar primero el marcador (goles local y visitante).");
        }
    }

    // Métodos para obtener datos
    public String getEquipoLocal() { return (String) cbEquipoLocal.getSelectedItem(); }
    public String getEquipoVisitante() { return (String) cbEquipoVisitante.getSelectedItem(); }
    public int getGolesLocal() { return Integer.parseInt(txtGolesLocal.getText().trim()); }
    public int getGolesVisitante() { return Integer.parseInt(txtGolesVisitante.getText().trim()); }
    public List<String> getGolesRegistrados() { return Collections.list(modeloGoles.elements()); }

    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnCancelar() { return btnCancelar; }

    // Combobox equipos (para seleccionar y escuchar cambios)
    public JComboBox<String> getCbEquipoLocal() { return cbEquipoLocal; }
    public JComboBox<String> getCbEquipoVisitante() { return cbEquipoVisitante; }
}
