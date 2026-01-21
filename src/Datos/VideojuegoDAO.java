package Datos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Conexion.Conexion;

//metodo para almacenar los datos en sql 
public class VideojuegoDAO {
    private Conexion conexion = new Conexion();

    public boolean registrar(Videojuego v) {
        Connection cn = conexion.conectar();
        // Nota: No incluimos el ID en el INSERT porque en MySQL lo pusiste como auto_increment
        String sql = "INSERT INTO videojuegos (titulo, plataforma, precio, stock) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getPlataforma());
            ps.setDouble(3, v.getPrecio());
            ps.setInt(4, v.getStock());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.getMessage());
            return false;
        } finally {
            try { cn.close(); } catch (SQLException e) {}
        }
    }
}