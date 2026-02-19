package mx.uacm.edu.championsmx.vista.componentes;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class PanelGoleadores extends JPanel {

    private final DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> sorter;

    public PanelGoleadores() {
        setLayout(new BorderLayout());
        setBackground(Color.white);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        //columnas de la tabla
        String[] columnas = {"Jugador", "Goles"};

        //Modelo de tabla
        modeloTabla = new DefaultTableModel(columnas, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if(columnIndex == 1){
                    return Number.class;
                }
                return String.class;
            }
        };

        // Tabla
        JTable tablaGoleadores = new JTable(modeloTabla);
        tablaGoleadores.setRowHeight(30);
        tablaGoleadores.setFont(new Font("Arial", Font.PLAIN, 14));
        tablaGoleadores.setFillsViewportHeight(true);

        // Encabezado
        JTableHeader header = tablaGoleadores.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 14));
        header.setBackground(new Color(44, 62, 143));
        header.setForeground(Color.WHITE);
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);

        // Render para centrar celdas
        DefaultTableCellRenderer centroRenderer = new DefaultTableCellRenderer();
        centroRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tablaGoleadores.getColumnModel().getColumn(0).setCellRenderer(centroRenderer);
        tablaGoleadores.getColumnModel().getColumn(1).setCellRenderer(centroRenderer);


        tablaGoleadores.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                }
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        });

        // Scroll
        JScrollPane scroll = new JScrollPane(tablaGoleadores);
        add(scroll, BorderLayout.CENTER);

    }

    public void mostrarGoleadores(List<Object[]> topGoleadores) {
        modeloTabla.setRowCount(0); // limpiar tabla

        if (topGoleadores != null) {
            for (Object[] fila : topGoleadores) {
                String nombre = (String) fila[0];
                Number goles = null;
                if (fila[1] instanceof Long) {
                    goles = ((Long) fila[1]).intValue();
                } else if (fila[1] instanceof Integer) {
                    goles = (Integer) fila[1];
                }
                modeloTabla.addRow(new Object[]{nombre, goles});
            }
        }
    }
}
