package es.uv.eu.emparejados.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */

public class LogicaJuego {
    private int filas;
    private int columnas;
    private String[][] tablero;
    private boolean[][] descubiertas;  // Casillas permanentemente destapadas
    private boolean[][] levantadas;    // Casillas temporalmente levantadas
    private int[] primeraSeleccion;    // [fila, columna] de la primera selección
    private int[] segundaSeleccion;    // [fila, columna] de la segunda selección
    private int puntos;
    private final int puntosIniciales;
    
    public LogicaJuego() {
        this.puntosIniciales=10;
        this.puntos = puntosIniciales;
    }

    public void setFilas(int filas) {
        this.filas = filas;
    }

    public void setColumnas(int columnas) {
        this.columnas = columnas;
    }

    public void crearParejas() {
        
        inicializarEstructuras();
        generarValoresAleatorios();
    }
    
    //Función para validar si las dimensiones del tablero son correctas
    protected boolean validarDimensiones() {
        
        boolean res = true;
        
        if (filas <= 0 || columnas <= 0) 
            
            res=false;
        
        
        if ((filas * columnas) % 2 != 0) 
  
            res=false;
        
        
        return res;
    }

    private void inicializarEstructuras() {
        tablero = new String[filas][columnas];
        descubiertas = new boolean[filas][columnas];
        levantadas = new boolean[filas][columnas];
        primeraSeleccion = null;
        segundaSeleccion = null;
    }

    private void generarValoresAleatorios() {
        List<String> valores = new ArrayList<>();
        int totalParejas = (filas * columnas) / 2;

        for (int i = 0; i < totalParejas; i++) {
            String valor = String.valueOf((char) ('A' + i));
            valores.add(valor);
            valores.add(valor);
        }

        Collections.shuffle(valores);

        int index = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = valores.get(index++);
                descubiertas[i][j] = false;
                levantadas[i][j] = false;
            }
        }
    }
    
    //Funcion principal de lógica de parejas
    public int casillaSeleccionada(int fila, int col) {
        
        //Si la casilla ya está levantada o descubierta devuelve 0
        if (!esSeleccionValida(fila, col)) return 0;
        
        //Comprueba si es primera o segunda selección
        if (primeraSeleccion == null) {
            manejarPrimeraSeleccion(fila, col);
            return 1;
        } 
        else 
            return manejarSegundaSeleccion(fila, col);
        
    }

    private boolean esSeleccionValida(int fila, int col) {
        return !descubiertas[fila][col] && !levantadas[fila][col];
    }

    private void manejarPrimeraSeleccion(int fila, int col) {
        levantadas[fila][col] = true;
        primeraSeleccion = new int[]{fila, col};
    }

    private int manejarSegundaSeleccion(int fila, int col) {
        levantadas[fila][col] = true;
        segundaSeleccion = new int[]{fila, col};

        if (sonPareja()) {
            marcarComoDescubiertas();
            return 2;
        } 
        else {
            return 3;
        }
    }
 
    private boolean sonPareja() {
        String valor1 = tablero[primeraSeleccion[0]][primeraSeleccion[1]];
        String valor2 = tablero[segundaSeleccion[0]][segundaSeleccion[1]];
        return valor1.equals(valor2);
    }

    private void marcarComoDescubiertas() {
        descubiertas[primeraSeleccion[0]][primeraSeleccion[1]] = true;
        descubiertas[segundaSeleccion[0]][segundaSeleccion[1]] = true;
    }

    public void bajarCasillas() {
        resetearEstadoTemporal();
        resetearSelecciones();
    }

    private void resetearEstadoTemporal() {
        if (primeraSeleccion != null) {
            levantadas[primeraSeleccion[0]][primeraSeleccion[1]] = false;
        }
        if (segundaSeleccion != null) {
            levantadas[segundaSeleccion[0]][segundaSeleccion[1]] = false;
        }
    }

    private void resetearSelecciones() {
        primeraSeleccion = null;
        segundaSeleccion = null;
    }
    
    
    //Función para saber si el juego se ha acabado o no
    public boolean juegoTerminado() {
        boolean res = true;
        
        //Si no quedan puntos se acaba
        if (puntos <= 0) 
            res = true;
        
        //Si quedan puntos, se comprueba si quedan casillas por acertar
        else{
            for (boolean[] fila : descubiertas) {
                for (boolean casilla : fila) {
                    if (!casilla)
                        res= false;
                }
            }
        }
        return res;
    }

    // Getters para el controlador
    public String getValorCasilla(int fila, int col) {
        return tablero[fila][col];
    }

    public int[] getPrimeraSeleccion() {
        return primeraSeleccion != null ? primeraSeleccion.clone() : null;
    }

    public int[] getSegundaSeleccion() {
        return segundaSeleccion != null ? segundaSeleccion.clone() : null;
    }

    public boolean estaDescubierta(int fila, int col) {
        return descubiertas[fila][col];
    }

    public boolean estaLevantada(int fila, int col) {
        return levantadas[fila][col];
    }
    
    
    //Sistema de puntuación
   
    public void descontarPunto() {
        if (puntos > 0) {
            puntos--;
        }
    }
    
    public int getPuntos() {
        return puntos;
    }
    
    protected void resetPuntos() {
        puntos = puntosIniciales;
    }
    
  
}