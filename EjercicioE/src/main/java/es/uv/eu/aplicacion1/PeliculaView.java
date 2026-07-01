/*
  * Clase PeliculaView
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
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PeliculaView extends JFrame {
    private PeliculaModel peliculas;
    private ListaPanel listaPanel;
    private JButton exit;
    private PeliculaMenu peliculaMenu;
    /**
     * 
     * @param peliculas 
     */
    public PeliculaView(PeliculaModel peliculas) {
        // Invoca al constructor de la superclase JFrame
        super("Aplicacion 1: Lista de películas");

        this.peliculas = peliculas;
        this.setLayout(new BorderLayout());

        // Tamaño del Frame
        this.setSize(700, 400);

        // Menú de la aplicación
        peliculaMenu = new PeliculaMenu();  // Inicializar el menú
        this.setJMenuBar(peliculaMenu);  // Añadir el menú a la ventana

        // Cabecera identificativa de la aplicación
        JLabel label = new JLabel("Lista de películas:");
        label.setFont(new Font("Sans", Font.BOLD, 14));

        // El panel con la lista de películas
        listaPanel = new ListaPanel(peliculas);
        listaPanel.mostrar();

        // El botón de salida
        exit = new JButton("Salir");
        exit.setActionCommand("buttonExit");

        // Añadir todos los componentes al frame
        this.add(label, BorderLayout.NORTH);
        this.add(listaPanel, BorderLayout.CENTER);
        this.add(exit, BorderLayout.SOUTH);

        this.setVisible(true);
    }
/**
 * 
 * @param actionListener 
 */
    public void setActionListener(ActionListener actionListener) {
        // Asignar el ActionListener al botón "Salir"
        exit.addActionListener(actionListener);

        // Asignar el ActionListener al menú "Salir"
        peliculaMenu.setActionListener(actionListener);
    }
}