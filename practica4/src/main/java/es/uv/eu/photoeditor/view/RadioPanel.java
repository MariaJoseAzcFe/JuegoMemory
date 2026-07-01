package es.uv.eu.photoeditor.view;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.*;
import javax.swing.event.ChangeListener;
/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class RadioPanel extends JPanel {
    private final JSlider slider;

    public RadioPanel() {
        this.setLayout(new BorderLayout());

        JLabel etiqueta = new JLabel("Grosor del círculo:");
        slider = new JSlider(JSlider.HORIZONTAL, 1, 1000, 50); 
        // Personalización del slider
        slider.setMajorTickSpacing(250);
        slider.setMinorTickSpacing(50);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);

        this.add(etiqueta, BorderLayout.WEST);
        this.add(slider, BorderLayout.CENTER);
    }
    
    public int getRadio() {
        return slider.getValue();
    }
    
    public void setChangeListener(ChangeListener sliderL){
        slider.addChangeListener(sliderL);
    }
    
}
