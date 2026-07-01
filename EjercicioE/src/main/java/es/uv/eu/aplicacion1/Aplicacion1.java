/*
  * Clase Aplicacion1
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
public class Aplicacion1 {
    public static void main(String[] args) {
        // Crear el modelo de películas
        PeliculaModel model = new PeliculaModel();
        creaPeliculas(model);

        // Crear la vista y pasarle el modelo
        PeliculaView view = new PeliculaView(model);
        PeliculaController controller = new PeliculaController(model,view);
        // Hacer visible la ventana
        view.setVisible(true);
    }

    static void creaPeliculas(PeliculaModel peliculas) {
        // Añadir películas al modelo
        peliculas.add(new Pelicula("2001: Una Odisea en el Espacio", "Stanley Kubrick", 1968, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("2046", "Wong Kar Wai", 2004, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Aeon Flux", "Karyn Kusama", 2005, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Alien, el octavo pasajero", "Ridley Scott", 1979, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Blade Runner", "Ridley Scott", 1982, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Contact", "Robert Zemeckis", 1997, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Las crónicas de Riddick", "David Twohy", 2004, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("Dune", "David Lynch", 1984, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("La guerra de los mundos", "Byron Haskin", 1953, Pelicula.CIENCIA_FICCION));
        peliculas.add(new Pelicula("El quinto elemento", "Jean Luc Besson", 1997, Pelicula.CIENCIA_FICCION));
    }
}