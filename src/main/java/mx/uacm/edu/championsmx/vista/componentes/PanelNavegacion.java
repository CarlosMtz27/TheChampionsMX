package mx.uacm.edu.championsmx.vista.componentes;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class PanelNavegacion extends JPanel {

    // Usamos un Map para asociar el nombre del panel con su botón
    private final Map<String, BotonNavegacion> botones = new HashMap<>();
    private Consumer<String> onBotonSeleccionado; // Callback para notificar a la vista principal

    public PanelNavegacion() {
        super(new FlowLayout(FlowLayout.CENTER));
        setBackground(Color.WHITE);
    }

    // Método para añadir botones dinámicamente
    public void agregarBoton(String texto, String nombrePanel) {
        BotonNavegacion boton = new BotonNavegacion(texto);
        boton.addActionListener(e -> {
            setBotonActivo(nombrePanel);
            // Si alguien está "escuchando", le notificamos qué panel mostrar
            if (onBotonSeleccionado != null) {
                onBotonSeleccionado.accept(nombrePanel);
            }
        });
        botones.put(nombrePanel, boton);
        this.add(boton);
    }

    // Método para establecer el listener desde la vista principal
    public void setOnBotonSeleccionado(Consumer<String> listener) {
        this.onBotonSeleccionado = listener;
    }

    // Gestiona qué botón se ve activo
    public void setBotonActivo(String nombrePanel) {
        botones.forEach((nombre, boton) -> {
            boton.setActivo(nombre.equals(nombrePanel));
        });
    }

    // Getter para que el controlador principal pueda acceder a los botones si es necesario
    public BotonNavegacion getBoton(String nombrePanel) {
        return botones.get(nombrePanel);
    }
}