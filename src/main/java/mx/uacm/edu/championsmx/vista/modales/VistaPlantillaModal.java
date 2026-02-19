package mx.uacm.edu.championsmx.vista.modales;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import mx.uacm.edu.championsmx.modelo.Jugador;
import mx.uacm.edu.championsmx.modelo.Posicion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class VistaPlantillaModal extends JDialog {
    private Long equipoId;

    private JTable tablaJugadores;
    private DefaultTableModel modeloTabla;

    private JTextField txtNombre;
    private JComboBox<Posicion> comboPosicion;
    private DatePicker datePicker;

    private JButton btnGuardar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    public VistaPlantillaModal(Long equipoId) {
        this.equipoId = equipoId;
        setTitle("Plantilla del Equipo");
        setModal(true);
        setSize(900, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(panelPrincipal, BorderLayout.CENTER);

        // Tabla de jugadores
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Posición", "Nacimiento"}, 0);
        tablaJugadores = new JTable(modeloTabla);
        tablaJugadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaJugadores.setRowHeight(30);
        tablaJugadores.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JScrollPane scrollTabla = new JScrollPane(tablaJugadores);
        scrollTabla.setPreferredSize(new Dimension(550, 350));
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        // Formulario lateral
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 245, 245));
        panelFormulario.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Nombre
        txtNombre = new JTextField();
        txtNombre.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtNombre.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1),
                "Nombre", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 12)));
        txtNombre.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 0;
        panelFormulario.add(txtNombre, gbc);

        // ComboBox Posición
        comboPosicion = new JComboBox<>();
        comboPosicion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        comboPosicion.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1),
                "Posición", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 12)));
        comboPosicion.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Posicion) {
                    setText(((Posicion) value).getNombre());
                } else {
                    setText("");
                }
                return this;
            }
        });
        comboPosicion.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 1;
        panelFormulario.add(comboPosicion, gbc);

        // DatePicker
        DatePickerSettings settings = new DatePickerSettings();
        settings.setAllowEmptyDates(true);
        settings.setFormatForDatesCommonEra("yyyy-MM-dd");
        settings.setFormatForDatesBeforeCommonEra("uuuu-MM-dd");

        datePicker = new DatePicker(settings);
        datePicker.setFont(new Font("SansSerif", Font.PLAIN, 15));
        datePicker.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1),
                "Fecha de Nacimiento", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 12)));
        datePicker.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 2;
        panelFormulario.add(datePicker, gbc);

        // Botones
        btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnGuardar.setBackground(new Color(39, 174, 96));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 3;
        panelFormulario.add(btnGuardar, gbc);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnEliminar.setBackground(new Color(192, 57, 43));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 4;
        panelFormulario.add(btnEliminar, gbc);

        btnLimpiar = new JButton("Limpiar campos");
        btnLimpiar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLimpiar.setBackground(new Color(52, 152, 219));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setPreferredSize(new Dimension(280, 45));
        gbc.gridy = 5;
        panelFormulario.add(btnLimpiar, gbc);

        panelPrincipal.add(panelFormulario, BorderLayout.EAST);

        // Listener para cargar datos de la tabla al formulario
        tablaJugadores.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaJugadores.getSelectedRow();
            if (fila >= 0) {
                txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
                String nombrePosicion = (String) modeloTabla.getValueAt(fila, 2);
                for (int i = 0; i < comboPosicion.getItemCount(); i++) {
                    if (comboPosicion.getItemAt(i).getNombre().equals(nombrePosicion)) {
                        comboPosicion.setSelectedIndex(i);
                        break;
                    }
                }
                try {
                    Date fecha = Date.valueOf((String) modeloTabla.getValueAt(fila, 3));
                    datePicker.setDate(fecha.toLocalDate());
                } catch (Exception ex) {
                    datePicker.clear();
                }
            }
        });

        // Botón limpiar
        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            comboPosicion.setSelectedIndex(-1);
            datePicker.clear();
            tablaJugadores.clearSelection();
        });
    }

    public void mostrarJugadores(List<Jugador> jugadores) {
        modeloTabla.setRowCount(0);
        for (Jugador j : jugadores) {
            if (j != null && j.getId() != null && j.getPosicion() != null) {
                modeloTabla.addRow(new Object[]{
                        j.getId(),
                        j.getNombre(),
                        j.getPosicion().getNombre(),
                        j.getFechaNacimiento().toString()
                });
            }
        }
    }

    public void cargarPosiciones(List<Posicion> posiciones) {
        comboPosicion.removeAllItems();
        for (Posicion p : posiciones) {
            comboPosicion.addItem(p);
        }
    }

    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }

    public JTextField getTxtNombre() { return txtNombre; }
    public JComboBox<Posicion> getComboPosicion() { return comboPosicion; }
    public DatePicker getDatePicker() { return datePicker; }
    public JTable getTablaJugadores() { return tablaJugadores; }

    public Long getEquipoId() { return equipoId; }

    public java.sql.Date getFechaSeleccionada() {
        LocalDate selectedDate = datePicker.getDate();
        return selectedDate != null ? java.sql.Date.valueOf(selectedDate) : null;
    }
}
