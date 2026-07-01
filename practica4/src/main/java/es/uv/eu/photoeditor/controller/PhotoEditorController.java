package es.uv.eu.photoeditor.controller;

import es.uv.eu.photoeditor.model.PhotoEditorModel;
import es.uv.eu.photoeditor.view.PhotoEditorView;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Ázcarate
 */
public class PhotoEditorController {
    private final PhotoEditorModel model;
    private final PhotoEditorView view;
    private Color color1, color2;
    public PhotoEditorController(PhotoEditorModel model, PhotoEditorView view) {
        this.model = model;
        this.view = view;
        ConfigurarListeners();
    }
    
    // Método para configurar los listeners en la Vista
    private void ConfigurarListeners() {
        view.configurarListeners(
            new LoadImageListener(),         
            new SaveImageListener(),         
            new ExitListener(),                  
            new ChangeColor1Listener(),    
            new ChangeColor2Listener(),    
            new RadioSliderListener(),          
            new ImagenMouseListener()       
        );
    }

    

    // Listener internos
    private class LoadImageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif", "tiff"));
            
            if (fileChooser.showOpenDialog(view) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                model.loadImagen(file);
                view.repaintImagen();
                JOptionPane.showMessageDialog(view, "Imagen cargada exitosamente");
            }
        }
    }

    private class SaveImageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new FileNameExtensionFilter("JPEG", "jpg"));
            
            if (fileChooser.showSaveDialog(view) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                model.saveImagen(file);
                JOptionPane.showMessageDialog(view, "Imagen guardada como: " + file.getName());
            }
        }
    }

    private class RadioSliderListener implements ChangeListener {
        @Override
        public void stateChanged(ChangeEvent e) {
            
            int radio = view.getSelectedRadio();
            view.setRadioPreview(radio);
        }
    }

    private class ImagenMouseListener extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent e) {
            int x = e.getX();
            int y = e.getY();
         
            int radio = view.getSelectedRadio();
            
          
            if (SwingUtilities.isLeftMouseButton(e)) {
                model.pintaCirculo(x, y,radio,color1,color2);
            } 
            
            else if (SwingUtilities.isRightMouseButton(e)) {
                model.borraImagen(x, y);
            }
            view.repaintImagen();
            
            if (SwingUtilities.isLeftMouseButton(e)) {
                model.pintaCirculo(x, y,radio,color1,color2);
            } 
        }
    
    }   
    
    
    private class ChangeColor1Listener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            
            color1 = ((JButton) e.getSource()).getBackground(); // obtiene el color del botón pulsado
            view.setColorPreview1(color1);             // actualiza el status panel
            
            
            }
    }
    
    
    private class ChangeColor2Listener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            
            color2 = ((JButton) e.getSource()).getBackground(); // obtiene el color del botón pulsado
            view.setColorPreview2(color2);  // actualiza el status panel
          
            
        }
    }
    
    private class ExitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
         
            System.exit(0);
        }
    }
}
