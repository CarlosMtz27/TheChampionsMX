package mx.uacm.edu.championsmx.vista.modales;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ModalAgregarEquipo extends JDialog {
    private final JTextField txtNombreEquipo;
    private final JButton btnGuardar;

    public ModalAgregarEquipo() {
        setTitle("Agregar Nuevo Equipo");
        setModal(true);
        setSize(350, 180);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);

        txtNombreEquipo = new JTextField();
        txtNombreEquipo.setBorder(BorderFactory.createTitledBorder("Nombre del equipo"));
        txtNombreEquipo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(39, 174, 96));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);

        panel.add(txtNombreEquipo);
        panel.add(Box.createVerticalStrut(15));
        panel.add(btnGuardar);

        add(panel, BorderLayout.CENTER);
    }

    public JTextField getTxtNombreEquipo() {
        return txtNombreEquipo;
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }
}