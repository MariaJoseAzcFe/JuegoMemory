package es.uv.eu.photoeditor.view;

import es.uv.eu.photoeditor.model.PhotoEditorModel;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.MouseListener; 
/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class ImagePanel extends JPanel {
    private final PhotoEditorModel model;
    
    public ImagePanel(PhotoEditorModel model){
        this.model = model;
        this.setPreferredSize(new Dimension(600,400));//para trabajar mejor con un layout manager
    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        BufferedImage imagen = model.getImagen();
        if(imagen != null){
            g.drawImage(imagen, 0, 0, this);
        }
    }
    
    public void setMouseListener(MouseListener clickImagen ){
       
        this.addMouseListener(clickImagen);
        
    }
}
