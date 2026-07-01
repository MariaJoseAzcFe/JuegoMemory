package es.uv.eu.photoeditor.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionListener;
/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class ColorPanel extends JPanel {
    private final List<JButton> botonesColor;
    

    public ColorPanel() {
        this.botonesColor = new ArrayList<>();
        this.setLayout(new GridLayout(5, 2)); 

        Color[] colores = {
            Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW,
            Color.MAGENTA, Color.ORANGE, Color.CYAN, Color.BLACK, Color.GRAY, Color.WHITE
        };

        for (Color color : colores) {
            JButton boton = new JButton();
            boton.setBackground(color);
            boton.setPreferredSize(new Dimension(30, 30));
            boton.setOpaque(true);
            boton.setBorderPainted(false);

            this.add(boton);
            botonesColor.add(boton);
        }
    }

    public List<JButton> getBotonesColor() {
        return botonesColor;
    }
    
    public void setActionListener(ActionListener colorL){
        
        for (JButton boton : botonesColor) {
                boton.addActionListener(colorL);
            }
    }
}
