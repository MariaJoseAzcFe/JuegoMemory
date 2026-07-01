package es.uv.eu.aplicacion4;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PeliculaView extends JFrame {
    private PeliculaModel peliculas;
    private ListaPanel listaPanel;
    private JButton exit;
    private PeliculaMenu peliculaMenu;

    public PeliculaView(PeliculaModel peliculas) {
        // Invoca al constructor de la superclase JFrame
        super("Aplicacion 1: Lista de peliculas");

        this.peliculas = peliculas;
        this.setLayout(new BorderLayout());

        // Tamaño del JFrame
        this.setSize(700, 400);

        // Menú de la aplicación
        peliculaMenu = new PeliculaMenu();
        this.setJMenuBar(peliculaMenu);

        // Cabecera identificativa de la aplicación
        JLabel label = new JLabel("Lista de películas:");
        label.setFont(new Font("Sans", Font.BOLD, 14));

        // El panel con la lista de películas
        listaPanel = new ListaPanel(peliculas);
        listaPanel.mostrar();

        // El botón de salida
        exit = new JButton("Salir");
        exit.setActionCommand("buttonExit");

        // Añade todos los componentes al JFrame
        this.add(label, BorderLayout.NORTH);
        this.add(listaPanel, BorderLayout.CENTER);
        this.add(exit, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    public void setActionListener(ActionListener actionListener) {
        exit.addActionListener(actionListener);
        peliculaMenu.setActionListener(actionListener);
    }
}
