/***
 * 
 * Ruben Bernal Ramos, CSI1
 */

package controladores;

import java.util.Scanner;

/**
 * Clase controladora de la aplicación
 * rbr - 291025
 */
public class Inicio {

	/**
	 * Método de entrada de la aplicación
	 * rbr - 291025
	 * @param args
	 */
	public static void main(String[] args) {
		
		//Variables
		int anyoActual, nacimiento, edad;
		Scanner sc = new Scanner(System.in);

		//Solicito el año actual y lo guardo en su variable
		System.out.println("Introduce el año actual: ");
		anyoActual = sc.nextInt();
		//Solicito el año de nacimiento y lo guardo en su variable
		System.out.println("Introduce el año de tu nacimiento: ");
		nacimiento = sc.nextInt();
		
		//Calculo la edad
		edad = anyoActual - nacimiento;
		
		//Muestro la edad del usuario por pantalla
		System.out.println("Tienes " + edad + " años de edad");
		
	}

}
