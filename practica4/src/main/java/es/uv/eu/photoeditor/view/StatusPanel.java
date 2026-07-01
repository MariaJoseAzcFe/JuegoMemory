package es.uv.eu.photoeditor.view;

import javax.swing.*;
import java.awt.*;
import java.awt.Color;
/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class StatusPanel extends JPanel {
    private final JLabel radioLabel;
    private final JLabel color1Label;
    private final JLabel color2Label;
    private final JPanel color1Preview;
    private final JPanel color2Preview;

    public StatusPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT)); 
        setBorder(BorderFactory.createTitledBorder("Estado Actual"));

        // Etiqueta y valor para el radio
        radioLabel = new JLabel("Radio: X");
        add(radioLabel);

        // Separador
        add(Box.createHorizontalStrut(20));

        // Color 1: Etiqueta + Panel de previsualización
        
        color1Label = new JLabel("Color 1:");
        add(color1Label);
        color1Preview = new JPanel();
        color1Preview.setBackground(Color.BLACK); // Valor por defecto
        color1Preview.setPreferredSize(new Dimension(20, 20));
        color1Preview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(color1Preview);

        // Separador
        add(Box.createHorizontalStrut(10));

        // Color 2: Etiqueta + Panel de previsualización
        color2Label = new JLabel("Color 2:");
        add(color2Label);
        color2Preview = new JPanel();
        color2Preview.setBackground(Color.WHITE); // Valor por defecto
        color2Preview.setPreferredSize(new Dimension(20, 20));
        color2Preview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(color2Preview);
    }

    // Métodos para actualizar los valores desde el controlador
    public void setRadio(int radio) {
        radioLabel.setText("Radio: " + radio);
    }

    public void setColor1(Color color) {
        color1Preview.setBackground(color);
    }

    public void setColor2(Color color) {
        color2Preview.setBackground(color);
    }
    
}