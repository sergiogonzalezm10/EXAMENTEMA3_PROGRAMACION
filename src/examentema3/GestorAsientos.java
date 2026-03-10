package examentema3;

import java.util.Scanner;
import  java.util.Arrays;

/*
 * Programa para gestionar las reservas de asientos en una sala de teatro. 
 * El programa permite mostrar la sala, reservar asientos sueltos o en grupo, confirmar o cancelar reservas, y mostrar estadísticas sobre el estado de los asientos.
 * El programa utiliza un array bidimensional para representar la sala de teatro, donde cada elemento representa el estado de un asiento (libre, reservado u ocupado).
 */

public class GestorAsientos {

	public static void main(String[] args) {
		
		//Inicio escáner
		Scanner sc = new Scanner(System.in);
		
		//Declaramos las variables para el número de filas y asientos por fila
		int fila = 6;
		int asiento = 10;
		
		
		//Array String para almacenar el número de butacas 
		char asientos[][] = new char[fila][asiento];

		
		//Llamamos al método para iniciar la sala con las butacas libres
		inicioSala(asientos);
		
		//Variable para almacenar la opción del menú
		int opcion;
		
		
		//Do-while que nos muestra el menú de opciones y nos permite seleccionar una opción siempre que esta sea distinta de 7.
		do {
			System.out.println(" ");
			mostrarMenu();
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			
			switch (opcion) {
			case 1:
				//Llamamos al método para mostra la sala de teatro
				mostrarSala(asientos);
				break;
			case 2:
				//Llamamos al método para reservar un asiento suelto
				asientoSuelto(asientos, sc);
				break;
			case 3:
				//Llamamos al método para reservar un grupo de asientos en una fila
				reservarGrupo(asientos, sc);
				break;
			case 4:
				//Llamamos al método para confirmar las reservas, cambiando el estado de los asientos reservados (R) a ocupados (O)
				confirmarReservas(asientos);
				break;
			case 5:
				//Llamamos al método para cancelar las reservas, cambiando el estado de los asientos reservados (R) a libres (L)
				cancelarReservas(asientos);
				break;
			case 6:
				//Llamamos al método para contar el estado de los asientos
				contarEstadoAsientos(asientos);
				break;
			case 7:
				//Opción para salir del programa
				System.out.println("Saliendo del programa...");
				break;
			default:
				//Opción no válida
				System.out.println("Opción no válida. Intente nuevamente.");
			}
			
		} while (opcion != 7);
		
		//Cerramos el escáner
		sc.close();
	}

		//Método para el menú de opciones para el teatro
		private static void mostrarMenu() {
		System.out.println("1.Mostrar sala");
		System.out.println("2.Reservar asiento suelto");
		System.out.println("3.Reservar grupo en una fila");
		System.out.println("4.Confirmar reservas (R -> O)");
		System.out.println("5. Cancelar reservas (R -> L)");
		System.out.println("6. Estadísticas");
		System.out.println("7.Salir");
		}

		/* 
		 * Método para iniciar la sala con las butacas libres (L)
		 */
			public static void inicioSala(char[][] asientos) {
				for (int i = 0; i < asientos.length; i++) {
					Arrays.fill(asientos[i], 'L');
				}
			}
				
		/* 
		 * Método para mostrar la sala de teatro tanto inicial como actualizada con sus reservas y ocupaciones
		 */
			public static void mostrarSala(char[][] asientos) {
				System.out.println("Sala de teatro:");
				for (int i = 0; i < asientos.length; i++) {
					for (int j = 0; j < asientos[i].length; j++) {
						System.out.print(asientos[i][j] + " ");
					}
					System.out.println();
				}
			}
			
		/* 
		 * Método para reservar un asiento suelto 
		 */
			public static void asientoSuelto(char[][] asientos, Scanner sc) {
				System.out.print("Ingrese el número de fila (0-5): ");
				int fila = sc.nextInt();
				System.out.println("Ingrese el asiento (0-5): ");
				int asiento = sc.nextInt();
				if (asientos[fila][asiento] == 'L') {
					asientos[fila][asiento] = 'R';
					System.out.println("Asiento reservado de forma exitosa.");
				} else {
					System.out.println("El asiento ya está reservado.");
				}
				}

			
			/* 
			 * Método para reservar un grupo de asientos en una fila
			 */
			public static void reservarGrupo(char[][] asientos, Scanner sc) {
				System.out.print("Ingrese el número de fila (0-5): ");
				int fila = sc.nextInt();
				System.out.print("Ingrese el número de asientos a reservar (1-10): ");
				int cantidad = sc.nextInt();
				
				if (cantidad > 10 || cantidad < 1) {
					System.out.println("Cantidad de asientos no válida. Intente nuevamente.");
					return;
				}
				
				boolean disponibles = true;
				for (int j = 0; j < cantidad; j++) {
					if (asientos[fila][j] != 'L') {
						disponibles = false;
						break;
					}
				}
				
				if (disponibles) {
					for (int j = 0; j < cantidad; j++) {
						asientos[fila][j] = 'R';
					}
					System.out.println("Grupo de asientos reservado de forma exitosa.");
				} else {
					System.out.println("No hay suficientes asientos disponibles en esa fila.");
				}
			}
			
			/* 
			 * Método para confirmas las reservas, cambiando el estado de los asientos reservados (R) a ocupados (O)
			 */		
			public static void confirmarReservas(char[][] asientos) {
				for (int i = 0; i < asientos.length; i++) {
					for (int j = 0; j < asientos[i].length; j++) {
						if (asientos[i][j] == 'R') {
							asientos[i][j] = 'O';
						}
					}
				}
				System.out.println("Reservas confirmadas.");
			}
			
			
			/* 
			 * Método para cancelar las reservas, cambiando el estado de los asientos reservados (R) a libres (L)
			 */		
			public static void cancelarReservas(char[][] asientos) {
				for (int i = 0; i < asientos.length; i++) {
					for (int j = 0; j < asientos[i].length; j++) {
						if (asientos[i][j] == 'R') {
							asientos[i][j] = 'L';
						}
					}
				}
				System.out.println("Reservas canceladas.");
			}
			
			 /* 
			 * Método para contar el estado de los asientos, mostrando el número de asientos libres, reservados y ocupados
			 */
			public static void contarEstadoAsientos(char[][] asientos) {
				int libres = 0;
				int reservados = 0;
				int ocupados = 0;
				
				for (int i = 0; i < asientos.length; i++) {
					for (int j = 0; j < asientos[i].length; j++) {
						if (asientos[i][j] == 'L') {
							libres++;
						} else if (asientos[i][j] == 'R') {
							reservados++;
						} else if (asientos[i][j] == 'O') {
							ocupados++;
						}
					}
				}
				
				//Imprimimos las estadísticas de los asientos
				System.out.println("Asientos libres: " + libres);
				System.out.println("Asientos reservados: " + reservados);
				System.out.println("Asientos ocupados: " + ocupados);
			}
			
			 /* 
			 * Método para validar la posición de los asientos, asegurándose de que el número de fila y asiento estén dentro de los límites establecidos
			 */
			public static boolean esPosicionValida(int fila, int asiento) {
				return fila >= 0 && fila < 6 && asiento >= 0 && asiento < 10;
			}
}
