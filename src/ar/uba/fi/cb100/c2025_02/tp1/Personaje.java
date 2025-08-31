package ar.uba.fi.cb100.c2025_02.tp1;

public class Personaje {

	public String nombre; // Nombre del personaje 
	public int vida; // Vida del personaje 
	public int posX; // Posicion X en el tablero
	public int posY; // Posicion Y en el tablero
	
	/** 
	 * Declaramos todos estos atributos publicos para poder acceder desde la clase juegos 
	 * de forma sencilla.
	 */
	
    
    public Personaje(String n, int v, int x, int y) {
        nombre = n;
        vida = v;
        posX = x;
        posY = posY;
    }
    
    public void mostrarDatos() {
    	System.out.println("Nombre: " + nombre);
    	System.out.println("Vida: " + vida);
    	System.out.println("Posicion: (" + posX + ", " + posY+ ")");
    }

}
