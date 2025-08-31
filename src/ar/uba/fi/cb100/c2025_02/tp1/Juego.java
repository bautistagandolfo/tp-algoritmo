package ar.uba.fi.cb100.c2025_02.tp1;

import ar.uba.fi.cb100.c2025_02.teclado.Teclado;

/**
 * Clase principal. Contiene menu y metodos para iniciar el juego
 */


public class Juego {

	public static void main(String[] args) {
		Teclado.inicializar(); // Inicializamos Scanner
		
		mostrarMenu(); // Mostramos el menu del juego
		
		Teclado.finalizar(); // Cerramos el scanner al finalizar
	}
	
	public static void imprimir(String texto) {
		System.out.println(texto);
	}
	
    public static void imprimirSinSalto(String texto) {
        System.out.print(texto);
    }
	
	public static void mostrarMenu() {
		int opcion; // Almacenaremos la opcion elegida por el usuario
		
		do {
			imprimir("Bienvenido");
			imprimir("1. Instrucciones");
			imprimir("2. Jugar");
			imprimir("3. Salir");
			imprimirSinSalto("Seleccione una opcion: ");
			
			opcion = Teclado.leerEntero();
			
			switch (opcion) {
				case 1:
					mostrarInstrucciones();
					break;
				case 2:
					iniciarJuego();
					break;
				case 3:
					imprimir("Gracias por jugar!");
					break;
				default:
					imprimir("La opcion elegida no es valida, intente nuevamente.");
			}
			
		} while (opcion != 3); // se repite hasta que el usuario elija salir 
	}
	
	public static void mostrarInstrucciones() {
		imprimir("\n---- INSTRUCCIONES ----");
		imprimir("Moverse con W (arriba), S (abajo), A (izquierda), D (derecha).");
		imprimir("Tu objetivo es derrotar a los 3 enemigos");
		imprimir("Si tu vida llega a 0, perdes!");
	}
	
	public static void iniciarJuego() {
		imprimir("Elija una dificultad:");
		imprimir("1. Facil");
		imprimir("2. Media");
		imprimir("3. Dificil");
		
		int dificultad;
		
		do {
			dificultad = Teclado.leerEntero();
			if (dificultad < 1 || dificultad > 3) {
				imprimir("Opicion invalida. Ingrese 1, 2 o 3: ");
			}
		} while (dificultad < 1 || dificultad > 3);
			
		int n, m, vidaInicial;
		
		if (dificultad == 1) { // facil
			n = m = 5;
			vidaInicial = 200;
		} else if (dificultad == 2) { // medio
			n = m = 7;	
			vidaInicial = 150;
		} else { // dificil
			n = m = 9;
			vidaInicial = 100;
		}
		
		imprimir("Iniciando partida en tablero de " + n + " X " + m );
		imprimir("Vida inicial del personaje: " + vidaInicial);
		
		// Calculamos la posicion central del tablero
		
		int centroX = n/2;
		int centroY = m/2;
		
		imprimirSinSalto("Ingrese el nombre de su Personaje: ");
		String nombrePersonaje = Teclado.leerLinea();
		
		// Creamos el personaje
		
		Personaje jugador  = new Personaje(nombrePersonaje, vidaInicial, centroX, centroY);
		imprimir("Personaje creado: " + nombrePersonaje + " En el centro del tablero: (" + centroX + ", " + centroY + ")");
		
		// creamos tablero vacio
		
		
		char[][] tablero = new char[n][m]; // matriz de tamaño n X m
		
		// inicializamos todas las casillas como vacias
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				tablero[i][j] = '.'; 
			}
		}
		
		// Colocamos el personaje en el centro del tablero
		
		tablero[centroX][centroY] = 'P';
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				imprimirSinSalto(tablero[i][j] + " ");
			}
			imprimir(""); // Salto de linea al final de cada fila 
		}
		
		String[] nombresEnemigos = {"E1", "E2", "E3"};
		int[] vidasEnemigos = {100, 100, 100};
		int[] posXEnemigos = new int[3];
		int[] posYEnemigos = new int[3];

		for (int i = 0; i < 3; i++) {
		    boolean colocado = false;
		    while (!colocado) {
		        int x = (int)(Math.random() * n);
		        int y = (int)(Math.random() * m);
		        if (tablero[x][y] == '.') { // casilla vacía
		            posXEnemigos[i] = x;
		            posYEnemigos[i] = y;
		            tablero[x][y] = 'E';
		            colocado = true;
		        }
		    }
		}
	
}
