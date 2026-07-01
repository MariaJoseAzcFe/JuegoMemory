package es.uv.eu.photoeditor.view;

import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class PhotoEditorMenuBar extends JMenuBar {
    
    private final JMenuItem cargarImagen ;
    private final JMenuItem guardarImagen;
    private  final JMenuItem salir;
    
    public PhotoEditorMenuBar(){
        JMenu menuArchivo = new JMenu("Archivo");
        
        cargarImagen = new JMenuItem("Cargar imagen...");
        guardarImagen = new JMenuItem("Guardar imagen...");
        salir = new JMenuItem("Salir");
        
        menuArchivo.add(cargarImagen);
        menuArchivo.add(guardarImagen);
        menuArchivo.add(salir);
        
        this.add(menuArchivo);
        
    }
    
    
    public JMenuItem getCargarImagen() {
        return cargarImagen;
    }

    public JMenuItem getGuardarImagen() {
        return guardarImagen;
    }

    public JMenuItem getSalir() {
        return salir;
    }
    
     public void setActionListener(ActionListener cargarImagenL, ActionListener guardarImagenL, ActionListener salirL ){
       
        cargarImagen.addActionListener(cargarImagenL);
        guardarImagen.addActionListener(guardarImagenL);
        salir.addActionListener(salirL);
        
    }
}
