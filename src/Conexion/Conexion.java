package Conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
//	insertar los datos de la conexión a la base de datos
	private static final String DATABASE  = "gamestore";
	private static final String PORT = "3307";
	private static final String URL = "jdbc:mysql://localhost:" + PORT + "/" + DATABASE;
	private static final String USER = "root";
	private static final String PASSWORD = ""; 
	
//	METODO PARA LA CONEXIÓN CON LA BASE DE DATOS ESTABLECIDA 
	public Connection conectar() {
		Connection conexion = null;
		
		try {
//			se csrga el driver descargado para hacer la conexión
			Class.forName("com.mysql.cj.jdbc.Driver");
			
//			establecer el enlace con la base de datos 
			conexion = DriverManager.getConnection(URL,USER,PASSWORD);
			System.out.println("✅ ¡Conexión exitosa a la base de datos: " + DATABASE + "!");
			
		}catch(ClassNotFoundException e){
			System.err.println("❌ Error: No se encontró el conector JAR.");
		}catch(SQLException e) {
			System.err.println("❌ Error de SQL: " + e.getMessage());
		}

		return conexion;
	}

}
