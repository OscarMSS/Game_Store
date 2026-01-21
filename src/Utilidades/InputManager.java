package Utilidades;
import java.util.Scanner;
import java.util.InputMismatchException;

public class InputManager {
//	inicializar el scanner 
	Scanner entrada = new Scanner(System.in);
//	creación de objeto para el manager menu
	MenuManager mensaje = new MenuManager();
	
//	metodo constructor
	public InputManager() {
	}
	
//	validar datos tipo int
	public int datoInt() {
//		inicialización de la variable de entrada
		int dato = 0;
		
//		ciclo para validar el dato 
		while(true) {
			try {
				dato = entrada.nextInt();
				entrada.nextLine();
				mensaje.guardadoCorrecto();
				return dato;
			}catch(InputMismatchException e) {
				mensaje.errorInt();
				entrada.next();
			}
		}
	}
	
//	validar datos tipo double 
	public double datoDouble() {
//		inicialización de la variable de entrada
		double dato = 0;
		
//		ciclo de validación
		while(true) {
			try {
				dato = entrada.nextDouble();
				entrada.nextLine();
				mensaje.guardadoCorrecto();
				return dato;
			}catch(InputMismatchException e) {
				mensaje.errorDouble();
				entrada.next();
			}
		}
	}
	
//	validar datos String solo letras y espacios 
	public String datoStringNormal() {
//		inicialización de la variable de entrada
		String dato = "";
		

//		ciclo de validación
		while(true) {
//			acepta el dato para validarlo
			dato = entrada.nextLine();
			
			if(dato.length() <= 100 && dato.matches("^\\p{L}+( \\p{L}+)*$")) {
				mensaje.guardadoCorrecto();
				return dato;
			}else {
				mensaje.errorString();
			}
		}
		
	}
	
//	validar datos string con letras y números 
	public String datoStringMixto() {
//		inicialización de variable de validación 
		String dato = ""; 
		
//		ciclo de validación 
		while(true) {
//			acepta el dato para validarlo
			dato = entrada.nextLine();
			
			if(dato.length()<=4 && dato.matches("^[A-Za-z0-9-]+$")) {
				mensaje.guardadoCorrecto();
				return dato;
			}else {
				mensaje.errorStringMixto();
			}
			
		}
	}

}
