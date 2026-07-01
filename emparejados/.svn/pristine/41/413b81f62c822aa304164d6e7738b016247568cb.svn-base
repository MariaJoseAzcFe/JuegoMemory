package es.uv.eu.emparejados.model;

/**
 *
 * @author Juan Pablo Gómez
 * @author María José Azcárate
 */
public class EmparejadosModel {
    private LogicaConfiguracion configuracion;
    private LogicaJuego juego;
    private LogicaHistorial historial;

    public EmparejadosModel() {
        this.configuracion = new LogicaConfiguracion();
        this.historial = new LogicaHistorial();
        this.juego = new LogicaJuego();
      
    }
    
    public void setFilas(int filas){
        juego.setFilas(filas);
    }
    
     public void setColumnas(int columnas){
        juego.setColumnas(columnas);
    }
     
    public void crearParejas(){
        juego.crearParejas();
    }
    
    
    public String getValorCasilla(int filas, int columnas){
        String resultado= juego.getValorCasilla(filas,columnas);
        return resultado;
    } 
    
    
    public int[] getPrimeraSeleccion() {
        return juego.getPrimeraSeleccion();
    }

    public int[] getSegundaSeleccion() {
        return juego.getSegundaSeleccion();
    }
  
    public int casillaSeleccionada(int fila, int col){
        return juego.casillaSeleccionada(fila,col);
    }
    
    public void bajarCasillas() {
        juego.bajarCasillas();
    }
    
    public boolean juegoTerminado(){
        return juego.juegoTerminado();
    }
    
    public void descontarPunto(){
        juego.descontarPunto();
    }
    
    public int getPuntos(){
        return juego.getPuntos();
    }
    
    public void resetPuntos(){
        juego.resetPuntos();
    }
   
    public boolean validarDimensiones() {
        return juego.validarDimensiones();
    }
}