package es.uv.eu.emparejados.controller;


import javax.swing.*;
import java.awt.*;
import es.uv.eu.emparejados.model.EmparejadosModel;
import es.uv.eu.emparejados.view.EmparejadosView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;


/**
 *
 * @author Juan Pablo Gómez
 * @author  María José Azcárate
 */
public class EmparejadosController {
    private final EmparejadosModel model;
    private final EmparejadosView view;
    int[] dimensiones;
    int filas;
    int columnas;
    
    
    public EmparejadosController(EmparejadosView view, EmparejadosModel model){
        this.view = view;
        this.model = model;
        configurarListenersMenu();
        
    }
    
    private void configuracion() {
        
        //Bucle para pedirle al usuario datos
        //hasta que sean correctos
        do{
            // Pedir al usuario las dimensiones
            dimensiones = view.VentanaPedirDimensiones();
            filas = dimensiones[0];
            columnas = dimensiones[1];

            // Guardar datos en el modelo
            model.setFilas(filas);
            model.setColumnas(columnas);
            
            if(!model.validarDimensiones())
                view.mostrarMensajeDimensionesErroneas("Datos erróneos, por favor, introduzca unos datos válidos.");
            
  
        //Comprobar si los datos son válidos
        }while(!model.validarDimensiones());
            
        
        
        model.crearParejas();

        // Aquí avisar a la vista para que cree el tablero con esas dimensiones
        view.inicializarTablero(filas, columnas);
       
    }
    
    private void configurarListeners(){
        view.configurarListenersJuego(new CasillasListener());
    }
    
    private void configurarListenersMenu(){
        view.configurarListenersMenu(new MenuListeners());
    }
    
    //Función para comenzar el juego de nuevo
    private void reiniciarJuego(){
       
        model.resetPuntos();
        view.actualizarPuntos(model.getPuntos());
        configuracion();
        configurarListeners();
       
       
       
        
    }
    
    private class CasillasListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // 1. Obtener coordenadas del botón pulsado
            String coordenadas = e.getActionCommand(); // Ej: "2,3" (formato "fila,columna")
            String[] partes = coordenadas.split(","); // Divide en ["2", "3"]
            int fila = Integer.parseInt(partes[0]); // Convierte a entero: 2
            int columna = Integer.parseInt(partes[1]); // Convierte a entero: 3

            // 2. Notificar al modelo sobre la selección
            int resultado = model.casillaSeleccionada(fila, columna); // El modelo decide qué pasa
            String valor = model.getValorCasilla(fila, columna); // Obtiene el valor (ej: "A")

            switch (resultado) {
                case 1: // Primera carta seleccionada
                    
                    // Revelar la carta
                    view.mostrarCarta(fila, columna, valor);
                    break;

                case 2: // Pareja correcta
                    
                    // Obtener coordenadas de ambas cartas
                    int[] primera = model.getPrimeraSeleccion(); 
                    int[] segunda = model.getSegundaSeleccion(); 
                    
                    //Revela la carta
                    view.mostrarCarta(fila, columna, valor);
                    
                    // Bloquear ambas cartas (quedan permanentemente visibles)
                    view.bloquearCarta(primera[0], primera[1]); 
                    view.bloquearCarta(segunda[0], segunda[1]);
                    
                    // Reinicia selecciones temporales
                    model.bajarCasillas(); 
            
                    // Verificar si todas las cartas están descubiertas
                    if (model.juegoTerminado()) {
                        view.mostrarMensajeFin("¡Has ganado!");
                        int opcion= view.mostrarOpcionesFin("¿Quieres jugar otra partida?");
                        if (opcion == 0) {
                         reiniciarJuego();
                        } 
                        else if (opcion == 1) {
                            // Cerrar juego
                            System.exit(0);
                        }
                    }
                    break;

                case 3: // Pareja incorrecta
                    
                    // Obtener las dos cartas seleccionadas
                    int[] sel1 = model.getPrimeraSeleccion();
                    int[] sel2 = model.getSegundaSeleccion();
            
                    // Mostrar ambas cartas temporalmente
                    view.mostrarParejaIncorrecta(sel1[0], sel1[1], model.getValorCasilla(sel1[0], sel1[1]));
                    view.mostrarParejaIncorrecta(sel2[0], sel2[1], model.getValorCasilla(sel2[0], sel2[1]));
                    
                    //Descontar puntos
                    model.descontarPunto(); 
                    view.actualizarPuntos(model.getPuntos());
                    
                    //Comprobar si la partida se ha acabado por puntos
                    if (model.juegoTerminado()) {
                        view.mostrarMensajeFin("Derrota...");
                        int opcion= view.mostrarOpcionesFin("¿Quieres jugar otra partida?");
                        if (opcion == 0) {
                         reiniciarJuego();
                        } 
                        else if (opcion == 1) {
                            // Cerrar juego
                            System.exit(0);
                        }
                    }
                    
                    // Temporizador para ocultar después de 1 segundo
                    Timer timer = new Timer(1000, ae -> {
                        // Ocultar ambas cartas
                        view.ocultarCarta(sel1[0], sel1[1]);
                        view.ocultarCarta(sel2[0], sel2[1]);
                        model.bajarCasillas(); // Reiniciar selecciones
                    });
                    timer.setRepeats(false); // Ejecutar solo una vez
                    timer.start(); // Iniciar el temporizador
                    break;
            }
        }
    }
    
    private class MenuListeners implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            switch (e.getActionCommand()) {
                case "JUGAR":
                    configuracion();
                    view.mostrarVista("JUEGO");
                    configurarListeners();
                    break;
                case "CONFIGURACION":
                    JOptionPane.showMessageDialog(null, "Aquí iría la configuración.");
                    break;
                case "INSTRUCCIONES":
                    JOptionPane.showMessageDialog(null, "¡Consigue encontrar todas las parejas escondidas en el tablero para ganar!");
                    break;
                case "AUTORES":
                    JOptionPane.showMessageDialog(null, "Trabajo realizado por Juan Pablo Gómez y María José Azcárate");
                    break;
                case "SALIR":
                    System.exit(0);
                    break;
            }
        }
    }
}



