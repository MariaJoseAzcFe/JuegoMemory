/*
  * Clase PeliculaModel
  *  
  * Entornos de Usuario, Practica 2 
  * 
  */
package es.uv.eu.aplicacion1;
  /**
  *
  * @author Maria Jose y Juan
  * @version 1.0
  * 
  */
import java.util.HashSet;

public class PeliculaModel {
    private HashSet<Pelicula> peliculas;

    public PeliculaModel() {
        peliculas = new HashSet<>();
    }

    /**
    * Anyade una pelicula a la coleccion
    * @param p La pelicula que debe anyadirse
    * @return verdadero si la operacion ha tenido exito o falso si no cabe
    */
    public boolean add(Pelicula p){
        return peliculas.add(p);
    }
    /**
     * te pone la pelicula en una sentencia
     * @return resultado
     */
    @Override
    public String toString(){
        String resultado="";
        for (Pelicula p : peliculas) {
            resultado=resultado+p.toString()+"\n";
        }
        return resultado; 
    }
    /**
     * 
     * @return la cantidad de peliculas
     */
    public int getNumPeliculas() {
        return peliculas.size();
    }
    /**
     * te dice la peli mas antigua
     * @return anyoMasAntiguo
     */
    public int getAnyoMasAntiguo() {
        int anyoMasAntiguo = Integer.MAX_VALUE;
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getAnyo() < anyoMasAntiguo) {
                anyoMasAntiguo = pelicula.getAnyo();
            }
        }
        return anyoMasAntiguo;
    }
    /**
     * Te dice la peli mas reciente
     * @return anyoMasModerno
     */
    public int getAnyoMasModerno() {
        int anyoMasModerno = Integer.MIN_VALUE;
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getAnyo() > anyoMasModerno) {
                anyoMasModerno = pelicula.getAnyo();
            }
        }
        return anyoMasModerno;
    }
}