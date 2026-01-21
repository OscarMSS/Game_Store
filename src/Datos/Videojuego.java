package Datos;

public class Videojuego {
//	atributos de la clase 
	private int id;
	private String titulo;
	private String plataforma;
	private double precio;
	private int stock;
	
//	metodo constructor de la clase
	public Videojuego(int id,String titulo,String plataforma,double precio,int stock) {
		this.id = id;
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
		this.stock = stock;
	}
	
//	metodo para mostrar los datos de los videojuegos
	public void mostrarDatos() {
		System.out.println("ID del videojuego: "+id);
		System.out.println("Titulo: "+titulo);
		System.out.println("Plataforma: "+plataforma);
		System.out.println("Precio: "+precio);
		System.out.println("Stock Disponible: "+stock);
	}
	
//	sección de getters
	
	public int getId() {
		return id;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public String getPlataforma() {
		return plataforma;
	}
	
	public double getPrecio() {
		return precio;
	}
	
	public int getStock() {
		return stock;
	}
	
//	sección de setters
	public void setId(int id) {
		this.id = id;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}
	
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}

}
