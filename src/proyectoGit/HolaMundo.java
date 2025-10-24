package proyectoGit;

import java.util.Scanner;

public class HolaMundo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Crear un objeto Scanner para leer del teclado
        Scanner teclado = new Scanner(System.in);

        // Pedir el nombre al usuario
        System.out.print("Introduce tu nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Introduce tu apellido: ");
        String apellido = teclado.nextLine();
        
        // Mostrar el saludo
        System.out.println("¡Hola, " + nombre +" "+ apellido+ "! Bienvenido al programa.");

        // Cerrar el Scanner
        teclado.close();
    }
}
