package mx.uacm.edu.championsmx.vista.componentes;

import javax.swing.*;
import java.awt.*;

public class BotonNavegacion extends JButton {

    private final Color COLOR_ACTIVO = new Color(44, 62, 143);
    private final Color COLOR_INACTIVO = new Color(220, 220, 220);

    public BotonNavegacion(String texto) {
        super(texto);
        setPreferredSize(new Dimension(140, 35));
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        // Por defecto, inicia como inactivo
        setActivo(false);
    }

    public void setActivo(boolean activo) {
        if (activo) {
            setBackground(COLOR_ACTIVO);
            setForeground(Color.WHITE);
        } else {
            setBackground(COLOR_INACTIVO);
            setForeground(Color.BLACK);
        }
    }
}