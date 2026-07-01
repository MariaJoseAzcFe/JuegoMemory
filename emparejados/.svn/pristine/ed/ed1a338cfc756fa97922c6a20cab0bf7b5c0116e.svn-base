package es.uv.eu.emparejados.view;


import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import es.uv.eu.emparejados.view.componentes.GamePanel;
import es.uv.eu.emparejados.view.componentes.ScorePanel;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class VentanaJuego extends JPanel {
    
    private final ScorePanel scorePanel;
    private  GamePanel gamePanel;
    private int filas;
    private int columnas;
    private GridBagConstraints gbc;
    
    public VentanaJuego(){
        
        scorePanel = new ScorePanel();
      
        this.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        // Panel izquierdo (30%)
        gbc.gridx = 0;
        gbc.weightx = 0.3;
        add(scorePanel, gbc);

        // Panel derecho (70%)
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        
    }
    
     public int[] VentanaPedirDimensiones() {
        String filasStr = JOptionPane.showInputDialog(null, "Introduce número de filas:");
        String columnasStr = JOptionPane.showInputDialog(null, "Introduce número de columnas:");

            filas = Integer.parseInt(filasStr);
            columnas = Integer.parseInt(columnasStr);

        return new int[]{filas, columnas};
    }
    
    public void configurarListenersJuego(ActionListener listener){
        gamePanel.setActionListener(listener);
    }
    
    
    public void inicializarTablero(int filas, int columnas){
        
        //Borrar tablero previo en caso de reiniciar juego
        if (gamePanel != null) 
            this.remove(gamePanel); 
        
        //Se instancia el panel de juego por primera vez
        gamePanel= new GamePanel(filas,columnas);
        
        add(gamePanel, gbc); // añadir al layout dinámicamente
        revalidate();
        repaint();
    }
    
     
    public void mostrarMensajeFin(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje, "Fin del Juego", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public int mostrarOpcionesFin(String mensaje) {
    Object[] opciones = {"Reiniciar", "Cerrar juego"};
    return JOptionPane.showOptionDialog(
        null,
        mensaje,
        "Fin del Juego",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null,
        opciones,
        opciones[0]
    );
}
    public void mostrarMensajeDimensionesErroneas(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje, "Datos erróneos", JOptionPane.INFORMATION_MESSAGE);
    }
    //Métodos públicos puente relacionados con casillas
    public void  mostrarCarta(int fila, int columna, String contenido){
        gamePanel.mostrarCarta(fila,columna,contenido);
    }
    
    public void mostrarParejaIncorrecta(int fila, int columna, String contenido) {
        gamePanel.mostrarParejaIncorrecta(fila, columna, contenido);
    }   
    
    public void ocultarCarta(int fila, int columna) {
        gamePanel.ocultarCarta(fila,columna);
    }
    
    public void bloquearCarta(int fila, int columna) {
        gamePanel.bloquearCarta(fila,columna);
    }
    
    public void actualizarPuntos(int nuevosPuntos) {
        scorePanel.actualizarPuntos(nuevosPuntos);
    }
}

