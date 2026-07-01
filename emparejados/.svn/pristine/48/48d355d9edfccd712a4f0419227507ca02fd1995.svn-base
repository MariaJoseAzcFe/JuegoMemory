package es.uv.eu.emparejados.view.componentes;


import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Juan Pablo Gómez
 * @author  María José Azcárate
 */

public class ScorePanel extends JPanel{
    private final JLabel puntosLabel;

    public ScorePanel() {
        
        
        this.setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);

        // Título
        JLabel titulo = new JLabel("Puntuación del jugador", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titulo, BorderLayout.NORTH);

        // Contador puntuación
        puntosLabel = new JLabel("10", SwingConstants.CENTER);
        puntosLabel.setFont(new Font("Arial", Font.BOLD, 36));
        puntosLabel.setPreferredSize(new Dimension(100, 100));
        puntosLabel.setOpaque(true);
        puntosLabel.setBackground(Color.WHITE);
        puntosLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(puntosLabel, BorderLayout.CENTER);
    }
    
    public void actualizarPuntos(int nuevosPuntos) {
        puntosLabel.setText(String.valueOf(nuevosPuntos));
        
        // Cambiar color si quedan pocos puntos (opcional)
        if (nuevosPuntos < 5) {
            puntosLabel.setForeground(Color.RED);
        } 
        
        else {
            puntosLabel.setForeground(Color.BLACK);
        }
    }
    
}
