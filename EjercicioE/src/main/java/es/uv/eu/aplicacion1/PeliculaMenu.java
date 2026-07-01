/*
  * Clase PeliculaMenu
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
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class PeliculaMenu extends JMenuBar {
    private JMenu file;
    private JMenuItem salir;
    private JMenu datos;
    private JMenuItem resumen;
    private JMenuItem creador;
    /**
     * menu
     */
    public PeliculaMenu() {
        // Menú Archivo
        file = new JMenu("Archivo");
        salir = new JMenuItem("Salir");
        salir.setActionCommand("ItemSalir");
        file.add(salir);

        // Menú Datos
        datos = new JMenu("Datos");
        resumen = new JMenuItem("Resumen");
        resumen.setActionCommand("ItemResumen");
        creador = new JMenuItem("Creador");
        creador.setActionCommand("ItemCreador");
        datos.add(resumen);
        datos.add(creador);

        // Añadir menús a la barra de menú
        this.add(file);
        this.add(datos);
    }
/**
 * 
 * @param actionListener 
 */
    public void setActionListener(ActionListener actionListener) {
        salir.addActionListener(actionListener);
        resumen.addActionListener(actionListener);
        creador.addActionListener(actionListener);
    }
}