package es.uv.eu.emparejados.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
/**
 *
 * @author Juan Pablo Gómez
 * @author  María José Azcárate
 */
public class Menu extends JPanel {

    private JButton btnJugar;
    private JButton btnConfiguracion;
    private JButton btnInstrucciones;
    private JButton btnAutores;
    private JButton btnSalir;

    public Menu() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
       

        btnJugar = new JButton("Jugar");
        btnConfiguracion = new JButton("Configuración");
        btnInstrucciones = new JButton("Instrucciones");
        btnAutores = new JButton("Autores");
        btnSalir = new JButton("Salir");

        Font fuente = new Font("Arial", Font.BOLD, 18);
        btnJugar.setFont(fuente);
        btnConfiguracion.setFont(fuente);
        btnInstrucciones.setFont(fuente);
        btnAutores.setFont(fuente);
        btnSalir.setFont(fuente);

        gbc.gridy = 0; add(btnJugar, gbc);
        gbc.gridy = 1; add(btnConfiguracion, gbc);
        gbc.gridy = 2; add(btnInstrucciones, gbc);
        gbc.gridy = 3; add(btnAutores, gbc);
        gbc.gridy = 4; add(btnSalir, gbc);
    }

    public void configurarListeners(ActionListener listener) {
        btnJugar.setActionCommand("JUGAR");
        btnConfiguracion.setActionCommand("CONFIGURACION");
        btnInstrucciones.setActionCommand("INSTRUCCIONES");
        btnAutores.setActionCommand("AUTORES");
        btnSalir.setActionCommand("SALIR");

        btnJugar.addActionListener(listener);
        btnConfiguracion.addActionListener(listener);
        btnInstrucciones.addActionListener(listener);
        btnAutores.addActionListener(listener);
        btnSalir.addActionListener(listener);
    }
}