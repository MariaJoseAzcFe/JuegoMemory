package es.uv.eu.euroconversor.controller;

import es.uv.eu.euroconversor.model.EuroConversorModel;
import es.uv.eu.euroconversor.view.EuroConversorView;
import java.awt.event.*;
import javax.swing.*;

public class EuroConversorController {
    private final EuroConversorModel model;
    private final EuroConversorView view;
    
    public EuroConversorController(EuroConversorModel model, EuroConversorView view) {
        this.model = model;
        this.view = view;
        
        configurarManejadores();
        view.setVisible(true);
    }
    
    private void configurarManejadores() {
        view.addWindowListener(new ManejadorCierre());
        view.setActionListener(new ManejadorEventos());
    }
    
    private class ManejadorCierre extends WindowAdapter {
        @Override
        public void windowClosing(WindowEvent e) {
            terminarPrograma();
        }
    }
    
    private class ManejadorEventos implements ActionListener {
        String numeros;
        @Override
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();
            
            try {
                switch (comando) {
                    case "Convert":
                        procesarConversion();
                        break;
                        
                    case "CLEAR":
                        limpiarCalculadora();
                        break;
                        
                    case "Salir":
                        terminarPrograma();
                        break;
                        
                    case "Change Rate":
                        cambiarTasaConversion();
                        break;
                        
                    default:
                        manejarEntradaNumerica(comando);
                        break;
                }
            } catch (NumberFormatException ex) {
                mostrarMensajeError("Entrada numérica no válida");
            }
        }
        
        private void procesarConversion() {
            numeros = view.ObtenerTexto();
            model.addDigit(numeros);
            String resultado = model.convert();
            view.MostrarResultado(resultado);
        }
        
        private void limpiarCalculadora() {
            model.reset();
            view.MostrarResultado("0");
        }
        
        private void cambiarTasaConversion() {
            String input = view.mostrarInputDialog();
            if (input != null && !input.isEmpty()) {
                float nuevaTasa = Float.parseFloat(input);
                model.setExchangeRate(nuevaTasa);
                view.ActualizarRate(input);
            }
        }
        
        private void manejarEntradaNumerica(String entrada) {
            view.MostrarResultado(model.addDigit(entrada));
        }
    }
    
    private void terminarPrograma() {
        System.exit(0);
    }
    
    private void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(view, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}