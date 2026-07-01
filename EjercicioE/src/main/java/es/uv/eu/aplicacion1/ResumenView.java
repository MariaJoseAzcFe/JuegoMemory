/*
  * Clase ResumenView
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

public class ResumenView extends JFrame {
    /**
     * te hace un resumen de las pelis
     * @param model 
     */
    public ResumenView(PeliculaModel model) {
        super("Resumen de Películas");
        setSize(400, 200);
        setLocationRelativeTo(null);

        int numPeliculas = model.getNumPeliculas();
        int añoMasAntiguo = model.getAnyoMasAntiguo();
        int añoMasModerno = model.getAnyoMasModerno();

        JLabel resumenLabel = new JLabel("Hay " + numPeliculas + " películas. La más antigua es del año " + añoMasAntiguo + " y la más moderna del año " + añoMasModerno + ".");
        resumenLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(resumenLabel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}