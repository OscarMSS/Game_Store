package Utilidades;

public class MenuManager {
//	metodo constructor
	public MenuManager() {
	}
	
//	metodo para mensaje de guardado correcto
	public void guardadoCorrecto(){
		System.out.println("✅ ¡Dato guardado exitosamente!");
	}
	
//	mensaje error int
	public void errorInt() {
		System.out.println("❌ Error: El campo solo admite números enteros, intentelo de nuevo.");
	}
	
//	mensaje error double
	public void errorDouble() {
		System.out.println("❌ Error: El campo solo admite números enteros, intentelo de nuevo.");
	}
	
//	mensaje error String normal
	public void errorString() {
		System.out.println("❌ Error: El campo solo admite letras y un solo espacio entre palabras (máx. 100 caracteres). Inténtelo de nuevo.");
	}
	
//	mensaje error String mixto
	public void errorStringMixto() {
		System.out.println("❌ Error: El ID solo puede contener letras sin acentos, números y guiones (máx. 4 caracteres).");
	}
	
//	menú de opciones 
	public void mostrarMenu() {
		System.out.println("=================== Game Store ===================");
		System.out.println("\nBienvenido al menú de gestíon de inventario de game store, por favor seleccione una de las siguientes opciones\n");
		System.out.println("_______________  Opciones _______________ \n");
		System.out.println("1). Registrar un nuevo videojuego.");
		System.out.println("2). Buscar un videojuego registrado.");
		System.out.println("3). Mostrar reporte completo de los videojuegos registrados.");
		System.out.println("4). Salir del sistema.");
	}
	
//	mensaje para pedir opcion
	public void pedirOpcion() {
		System.out.println("\nPor favor elija una opción.");
	}
	
//	mensaje para pedir al usuario la id del juego 
	public void pedirId() {
		System.out.println("Por favor, ingrese el id del jeugo.");
	}
	
//	mensaje para pedir al usuario el titulo del juego 
	public void pedirTitulo() {
		System.out.println("Por favor, ingrese el titulo del jeugo.");
	}
	
//	mensaje para pedir al usuario la plataforma del juego 
	public void pedirPlataforma() {
		System.out.println("¿En que plataforma se puede jugar el juego?");
	}
	
//	mensaje para pedir al usuario el precio del juego 
	public void pedirPrecio() {
		System.out.println("Por favor, ingrese el precio del juego.");
	}
	
//	mensaje para pedir al usuario el stock disponible del juego 
	public void stockDisponible() {
		System.out.println("¿Cuantas unidades disponibles hay del juego?");
	}
	
//	mensaje para pedir opcion
	public void pedirIdBuscar() {
		System.out.println("\nIngrese el ID que desea consultar.");
	}
	
	public void buscarVideojuego() {
		System.out.println("__________________ Información del videojuego __________________");
	}
	
	public void errorBuscar() {
		System.out.println("No existe un videojuego con ese ID ");
	}
	
	public void reporteStock() {
		System.out.println(" ___________________ reporte completo de los videojuegos registrados ___________________");
	}
	
	public void Default() {
		System.out.println("Opción no valida, intentlo de nuevo");
	}
}
