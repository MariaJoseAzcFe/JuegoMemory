/*
  * Clase ListaPanel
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
import javax.swing.*;
import java.awt.*;

public class ListaPanel extends JPanel {
    private PeliculaModel peliculas;
    private JTextArea textArea;
    private JScrollPane scroll;
    /**
     * 
     * @param peliculas 
     */
    public ListaPanel(PeliculaModel peliculas){
        
        this.peliculas = peliculas;
        
        setLayout(new BorderLayout());
        textArea = new JTextArea(20,60);
        textArea.setEditable(false);
        textArea.setEditable(false);
        textArea.setBackground(Color.lightGray);
        textArea.setForeground(Color.black);
        textArea.setFont(new Font("Sans",Font.BOLD, 12));
        scroll=new JScrollPane(textArea);
        
        this.add(scroll, BorderLayout.CENTER);
        this.setVisible(true);
    }
    /**
     * no devuelve nada(muestra las peliculas)
     */
    public void mostrar(){
        textArea.append(peliculas.toString());
        
    }
}
