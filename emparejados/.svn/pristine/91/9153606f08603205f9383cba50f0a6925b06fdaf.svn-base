package es.uv.eu.emparejados.view.componentes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
/**
 *
 * @author Juan Pablo Gómez
 * @author  María José Azcárate
 */
public class GamePanel extends JPanel{
    private JButton[][] casillas;
    private int filas;
    private int columnas;
    
    public GamePanel(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        setLayout(new GridLayout(filas, columnas, 5, 5)); 
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(240, 240, 240));
        
        inicializarTablero();
    }
    
    private void inicializarTablero() {
        casillas = new JButton[filas][columnas];
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                JButton boton = new JButton();
                boton.setPreferredSize(new Dimension(80, 80));
                boton.setBackground(Color.YELLOW);
                boton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
                boton.setFont(new Font("Arial", Font.BOLD, 24));
                
                boton.setActionCommand(i + "," + j); // Coordenadas como comando
                
                casillas[i][j] = boton;
                add(boton);
            }
        }
        
       
    }
    
   
    
    public void mostrarCarta(int fila, int columna, String contenido) {
        casillas[fila][columna].setText(contenido);
        casillas[fila][columna].setBackground(new Color(200, 230, 255));
        casillas[fila][columna].setEnabled(false);
    }
    
    public void mostrarParejaIncorrecta(int fila, int columna, String contenido) {
        casillas[fila][columna].setText(contenido);
        casillas[fila][columna].setBackground(new Color(255, 150, 150));
        casillas[fila][columna].setEnabled(false);
    }
    
    public void ocultarCarta(int fila, int columna) {
        casillas[fila][columna].setText("");
        casillas[fila][columna].setBackground(Color.YELLOW);
        casillas[fila][columna].setEnabled(true);
    }
    
    public void bloquearCarta(int fila, int columna) {
        casillas[fila][columna].setBackground(new Color(150, 255, 150));
        casillas[fila][columna].setEnabled(false);
    }
    
    public void setTema(Color colorFondo, Color colorBorde) {
        for (JButton[] fila : casillas) {
            for (JButton boton : fila) {
                boton.setBackground(colorFondo);
                boton.setBorder(BorderFactory.createLineBorder(colorBorde, 2));
            }
        }
    }
    
    public void setActionListener(ActionListener listener) {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                casillas[i][j].addActionListener(listener);
            }
        }
    }
}
