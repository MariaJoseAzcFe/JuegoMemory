/*
  * Clase PeliculaController
  *  
  * Entornos de Usuario, Practica 2 
  * 
  */
package es.uv.eu.aplicacion1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

  /**
  *
  * @author Maria Jose y Juan
  * @version 1.0
  * 
  */
public class PeliculaController {
    private PeliculaModel model;
    private PeliculaView view;
    /**
     * 
     * @param model
     * @param view 
     */
    public PeliculaController(PeliculaModel model, PeliculaView view) {
        this.model = model;
        this.view = view;

        view.addWindowListener(new PeliculaControllerWindowListener());
        view.setActionListener(new PeliculaControllerActionListener());
    }
    /**
     * controla la ventana
     */
    class PeliculaControllerWindowListener extends WindowAdapter {
        @Override
        public void windowClosing(WindowEvent e) {
            System.out.println("PeliculaController: Cerrar ventana.");
            System.exit(0);
        }
    }
    /**
     * maneja los eventos de accion
     */
    class PeliculaControllerActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent ae) {
            String command = ae.getActionCommand();
            switch (command) {
                case "buttonExit":
                    System.out.println("PeliculaController: Botón 'Salir'.");
                    System.exit(0);
                    break;
                case "ItemSalir":
                    System.out.println("PeliculaController: Menú 'Salir'.");
                    System.exit(0);
                    break;
                case "ItemResumen":
                    System.out.println("PeliculaController: Menú 'Resumen'.");
                    new ResumenView(model);
                    break;
                case "ItemCreador":
                    System.out.println("PeliculaController: Menú 'Creador'.");
                    new CreadorView();
                    break;
                default:
                    System.out.println("PeliculaController: Comando '" + command + "' no reconocido.");
                    break;
            }
        }
    }
}
