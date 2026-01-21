package Main;
import java.sql.Connection;
import Conexion.Conexion;
import Controlador.Controlador;

public class Main {

	public static void main(String[] args) {
//		se crea un objeto de la clase conexion para probar que la conexión sea buena 
		Conexion instancia = new Conexion();
		Connection cn = instancia.conectar();
		
		if(cn != null) {
			System.out.println("Todo está listo para empezar a programar.");
			try { cn.close(); 
			} catch (Exception e) {}
		}
		
//		se crea un objeto para iniciar la aplicación 
		Controlador app = new Controlador();
		app.iniciarApp();
	}

}
