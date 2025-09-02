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
			n = m = 8;
			vidaInicial = 200;
		} else if (dificultad == 2) { // medio
			n = m = 12;	
			vidaInicial = 150;
		} else { // dificil
			n = m = 16;
			vidaInicial = 100;
		}
		
		imprimir("Iniciando partida en tablero de " + n + " X " + m );
		imprimir("Vida inicial del personaje: " + vidaInicial);
		
		// Calculamos la posicion central del tablero
		
		int centroX = n/2;
		int centroY = m/2;
		
		
		Teclado.leerLinea(); // El scanner tiene el salto de linea del leerEntero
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
		
		
		// datos del enemigo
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
		
		
		imprimirTablero(tablero, jugador);
		
		bucleJuego(tablero, jugador, posXEnemigos, posYEnemigos, vidasEnemigos);

		}
	
	public static void imprimirTablero(char[][] tablero, Personaje jugador) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
		
	
	public static void bucleJuego(char tablero [][], Personaje jugador, int[] posXEnemigos, int[] posYEnemigos, int[] vidasEnemigos) {
		boolean jugando = true; // mientras sea verdadero, sigue el juego
		
		
		
		
		while (jugando) {
			imprimir("\nTurno de " + jugador.nombre +". Vida actual: " + jugador.vida);
			
			imprimirTablero(tablero, jugador);
			
			imprimirSinSalto("Ingrese un movimiento (W/A/S/D): ");
			String movimiento = Teclado.leerLinea().toUpperCase(); // leemos el movimiento y pasamos el string a mayuscula para trabajar mas comodo
			
			int nuevaX = jugador.posX;
			int nuevaY = jugador.posY;
			
			// Calculamos nueva posicion segun el movimiento
			
			switch (movimiento) {
			
			case "W": nuevaX--; break;
			case "S": nuevaX++; break;
			case "D": nuevaY++; break;
			case "A": nuevaY--; break;
			default: imprimir("¡Movimiento invalido! Ingrese un movimiento valido (A/W/S/D)."); continue;
			}
			
			// Para que si esta en un borde y quiere moverse fuera del limite aparezca en el lado contrario
			nuevaX = (nuevaX + tablero.length) % tablero.length;
			nuevaY = (nuevaY + tablero[0].length) % tablero[0].length;
			
			// verificamos si hay enemigos en la nueva posicion
			
			boolean enemigoEncontrado = false;
	        for (int i = 0; i < posXEnemigos.length; i++) {
	            if (posXEnemigos[i] == nuevaX && posYEnemigos[i] == nuevaY && vidasEnemigos[i] > 0) {
	                imprimir("¡Has encontrado un enemigo! Pierdes 20 de vida.");
	                jugador.vida -= 20;
	                vidasEnemigos[i] = 0; // enemigo eliminado
	                enemigoEncontrado = true;
	                break;
	            }
	        }
			
			// Actualizamos el tablero, donde estaba P pasa a haber un "."
			
	        tablero[jugador.posX][jugador.posY] = '.'; // donde estaba el jugador ahora está vacío
	        jugador.posX = nuevaX;
	        jugador.posY = nuevaY;
	        if (!enemigoEncontrado) {
	            tablero[nuevaX][nuevaY] = 'P';
	        }
	        
	        for (int i = 0; i < tablero.length; i++) {
	            for (int j = 0; j < tablero[0].length; j++) {
	                imprimirSinSalto(tablero[i][j] + " ");
	            }
	            imprimir("");
	        }

	        // Verificamos si el jugador perdió
	        if (jugador.vida <= 0) {
	            imprimirTablero(tablero, jugador);
	            imprimir("¡Has perdido! Tu vida llegó a 0.");
	            jugando = false;
	        }

	        // Verificamos si todos los enemigos fueron eliminados
	        boolean todosMuertos = true;
	        for (int vida : vidasEnemigos) {
	            if (vida > 0) {
	                todosMuertos = false;
	                break;
	            }
	        }
	        if (todosMuertos) {
	            imprimirTablero(tablero, jugador);
	            imprimir("¡Felicidades! Has derrotado a todos los enemigos.");
	            jugando = false;
	        }
			
			
			
			
		}
			
	
	}
	
		
	
	
}
