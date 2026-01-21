package Controlador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Datos.VideojuegoDAO;
import Conexion.Conexion;
import Datos.Videojuego;
import Utilidades.MenuManager;
import Utilidades.InputManager;
import java.util.ArrayList;


public class Controlador {
//	metodo constructor de la clase 
	public Controlador() {
	}
	
//	inicialización de complementos necesarios 
//	creación de la lista donde se almacenaran los juegos temporalmente 
	private ArrayList<Videojuego>inventario = new ArrayList<>();
	
//	creación de objetos que manejaran los mensajes y entrada de datos 
	InputManager entrada = new InputManager();
	MenuManager mensaje = new MenuManager();
	VideojuegoDAO registro = new VideojuegoDAO();
	
	
//	metodo motos de la aplicación
	public void iniciarApp() {
//		inicialización de variables 
		int opcion;
		boolean bandera = false;
		
		do {
			System.out.println("\n");
//			imprime el menú de opciones 
			mensaje.mostrarMenu();
//			solicita la opción deseada al usuario 
			mensaje.pedirOpcion();
			opcion = entrada.datoInt();
			
//			switch con las distintas opciones 
			switch(opcion) {
			
			case 1 :
//				inicializar las variables para registrar un videojuego
				int id;
				String titulo;
				String plataforma;
				double precio;
				int stock;
				
//				solicitar al usuario los datos
				mensaje.pedirId();
				id = entrada.datoInt();
				
				mensaje.pedirTitulo();
				titulo = entrada.datoStringNormal();
				
				mensaje.pedirPlataforma();
				plataforma = entrada.datoStringNormal();
				
				mensaje.pedirPrecio();
				precio = entrada.datoDouble();
				
				mensaje.stockDisponible();
				stock = entrada.datoInt();
				
//				almacenar el juego en el array
		        inventario.add(new Videojuego(id, titulo, plataforma, precio, stock));
		        registro.registrar(new Videojuego(id,titulo, plataforma, precio, stock));
				break;
				
			case 2 :
				int idBuscado;
				mensaje.pedirIdBuscar();
				idBuscado = entrada.datoInt();
				buscarJuego(idBuscado);
				break;
			case 3 :
				mensaje.reporteStock();
				for (Videojuego videojuego : inventario) {
					videojuego.mostrarDatos();
				}
				break;
			case 4 :
				bandera = true;
				break;	
			default :
				mensaje.Default();
				break;
			}
			
		}while(!bandera);
	}
	
//	metodo para buscar el juego por el id 
	
	public void buscarJuego(int idBuscado) {
	boolean encontrado = false;
	
	for (Videojuego videojuego : inventario) {
		if(videojuego.getId() == idBuscado) {
			mensaje.buscarVideojuego();
			videojuego.mostrarDatos();
			encontrado = true;
			break;
		}
	}if(!encontrado) {
		mensaje.errorBuscar();
	}
  }	
}
