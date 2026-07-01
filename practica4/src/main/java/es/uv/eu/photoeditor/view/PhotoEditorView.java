package es.uv.eu.photoeditor.view;

import javax.swing.*;
import java.awt.*;
import es.uv.eu.photoeditor.model.PhotoEditorModel;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import javax.swing.event.ChangeListener;  
import java.awt.event.MouseListener; 

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class PhotoEditorView extends JFrame { 
    
    private final ImagePanel imagePanel;
    private final SelectPanel selectPanel;
    private final RadioPanel radioPanel;
    private final PhotoEditorMenuBar editorMenu;
    private final StatusPanel statusPanel;
   
    
     /**
     * Constructor
     *
     * @param model
     */   
    public PhotoEditorView(PhotoEditorModel model){
        super("Photo Editor");
         
        imagePanel = new ImagePanel(model);
        selectPanel = new SelectPanel();
        editorMenu = new PhotoEditorMenuBar();
        statusPanel = new StatusPanel();
        radioPanel = new RadioPanel();
        
        this.setLayout(new BorderLayout());
                  
        this.setJMenuBar(editorMenu);
        this.add(statusPanel, BorderLayout.NORTH);
        this.add(radioPanel, BorderLayout.SOUTH);
        this.add(selectPanel, BorderLayout.WEST);
        this.add(imagePanel, BorderLayout.CENTER);
        
        //Sugerencias Chat, ya hemos comprobado que hacen
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack(); 
        this.setLocationRelativeTo(null); 
        this.setVisible(true); 
        
}
        public void repaintImagen(){
            imagePanel.repaint();
        }
       
        /**
        * Devuelve el valor actual del control deslizante de radio.
        *
        * @return valor seleccionado del slider de radio
        */
        public int getSelectedRadio(){
            return radioPanel.getRadio();
        }
        
        /**
        * Coloca en el status panel el color 1 seleccionado
        *
        * 
        * @param color
        */
        public void setColorPreview1(Color color){
            statusPanel.setColor1(color);
        }
        
        
        /**
        * Coloca en el status panel el color 2 seleccionado
        *
        * @param color
        */
        public void setColorPreview2(Color color){
            statusPanel.setColor2(color);
        }
        
        /**
        * Coloca en el status panel el radio seleccionado
        *
        * 
        * @param radio
        */
        public void setRadioPreview(int radio){
            statusPanel.setRadio(radio);
        }
        // Método para configurar todos los listeners desde el Controlador
        public void configurarListeners(
            ActionListener cargarImagenListener,
            ActionListener guardarImagenListener,
            ActionListener salirListener,
            ActionListener colorPanel1Listener,
            ActionListener colorPanel2Listener,
            ChangeListener sliderListener,
            MouseListener imagenMouseListener) {
        
        // Asignar los listeners del menú
            editorMenu.setActionListener(cargarImagenListener,guardarImagenListener,salirListener);
            
   
        // Asignar los listeners a los botones de los paneles de color
            selectPanel.setActionListener(colorPanel1Listener, colorPanel2Listener);
        // Asignar el listener al slider
            radioPanel.setChangeListener(sliderListener);
        
        // Asignar el listener al panel de imagen
            imagePanel.setMouseListener(imagenMouseListener);
    }
        
        
}

