/*
  * Clase CreadorView
  *  
  * Entornos de Usuario, Practica 2 
  * 
  */
package es.uv.eu.aplicacion1;
  /**
  *
  * @author Maria Jose y Juan
  * @version 1.0
  * 
  */
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class CreadorView extends JFrame {
    /**
     * muestra los creadores
     */
    public CreadorView() {
        super("Creadores");
        setSize(400, 200);
        setLocationRelativeTo(null);

        JLabel creadorLabel = new JLabel("Desarrollado por: Juan Pablo Gómez y María José Azcárate");
        creadorLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(creadorLabel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}