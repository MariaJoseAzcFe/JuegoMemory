package es.uv.eu.photoeditor.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class SelectPanel extends JPanel {
    private final ColorPanel colorPanel1;
    private final ColorPanel colorPanel2;

    public SelectPanel() {
        this.setLayout(new GridLayout(2, 1, 10, 0)); // 1 fila, 2 columnas, con algo de espacio horizontal

        colorPanel1 = new ColorPanel();
        colorPanel2 = new ColorPanel();

        // Etiquetas para cada panel
        JPanel panelConEtiqueta1 = new JPanel(new BorderLayout());
        panelConEtiqueta1.add(new JLabel("Color 1", SwingConstants.CENTER), BorderLayout.NORTH);
        panelConEtiqueta1.add(colorPanel1, BorderLayout.CENTER);

        JPanel panelConEtiqueta2 = new JPanel(new BorderLayout());
        panelConEtiqueta2.add(new JLabel("Color 2", SwingConstants.CENTER), BorderLayout.NORTH);
        panelConEtiqueta2.add(colorPanel2, BorderLayout.SOUTH);

        this.add(panelConEtiqueta1);
        this.add(panelConEtiqueta2);
    }

    public void setActionListener(ActionListener color1L, ActionListener color2L){
        colorPanel1.setActionListener(color1L);
        colorPanel2.setActionListener(color2L);
        
    }
 
}
