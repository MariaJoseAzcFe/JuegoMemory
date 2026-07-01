package es.uv.eu.emparejados.view;


import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import es.uv.eu.emparejados.view.VentanaJuego;

/**
 *
 * @author Juan Pablo Gómez
 * @author  María José Azcárate
 */
public class EmparejadosView extends JFrame {
    
    private CardLayout cardLayout;
    private JPanel contenedorCentral;
    private VentanaJuego ventanaJuego;
    private Menu menu;
   

    

    public EmparejadosView() {
           
          cardLayout = new CardLayout();
          ventanaJuego = new VentanaJuego();
          menu = new Menu();
          
          contenedorCentral = new JPanel(cardLayout);
          
          contenedorCentral.add(menu, "MENU");
          contenedorCentral.add(ventanaJuego, "JUEGO");
          add(contenedorCentral);

          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setSize(800, 600);
          setLocationRelativeTo(null);
          setVisible(true);
    }
    
    // Mostrar distintas pantallas
    public void mostrarVista(String nombreVista) {
        cardLayout.show(contenedorCentral, nombreVista);
    }

    //Listeners de las casillas
    public void configurarListenersJuego(ActionListener listener){ 
        ventanaJuego.configurarListenersJuego(listener);
       
    }
    
    //Listeners de las opciones del menú
    public void configurarListenersMenu(ActionListener listener){
        menu.configurarListeners(listener);
    }
    
    //Ventana para seleccionar tamaño de tablero
    public int[] VentanaPedirDimensiones(){
        return ventanaJuego.VentanaPedirDimensiones();
        
    }
    
    public void inicializarTablero(int filas, int columnas){
        ventanaJuego.inicializarTablero(filas,columnas);
    }
    
    public void mostrarMensajeFin(String mensaje){
        ventanaJuego.mostrarMensajeFin(mensaje);
    }
    
    //Mensaje de error dimensiones no válidas
    public void mostrarMensajeDimensionesErroneas(String mensaje){
        ventanaJuego.mostrarMensajeDimensionesErroneas(mensaje);
    }
    
    //Ventana para reiniciar partida o salir
    public int mostrarOpcionesFin(String mensaje){
        return ventanaJuego.mostrarOpcionesFin(mensaje);
    }
    
    //Métodos públicos puente relacionados con casillas
    public void  mostrarCarta(int fila, int columna, String contenido){
        ventanaJuego.mostrarCarta(fila,columna,contenido);
    }
    
    public void mostrarParejaIncorrecta(int fila, int columna, String contenido) {
        ventanaJuego.mostrarParejaIncorrecta(fila, columna, contenido);
    } 
    
    public void ocultarCarta(int fila, int columna) {
        ventanaJuego.ocultarCarta(fila,columna);
    }
    
    public void bloquearCarta(int fila, int columna) {
        ventanaJuego.bloquearCarta(fila,columna);
    }
    
    //Métodos puente puntos
    public void actualizarPuntos(int nuevosPuntos) {
        ventanaJuego.actualizarPuntos(nuevosPuntos);
    }
}
