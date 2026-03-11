package dao;

import java.sql.*;

public class UsuarioDAO {

    public static boolean iniciarSesion(plantilla.Usuario usuario){
        try{
            Connection conexion = conexionBD.Conexion.getConexion();

            String sql="SELECT * FROM usuarios WHERE  nombre = ? AND password = ?";
            PreparedStatement querry=conexion.prepareStatement(sql);
            querry.setString(1, usuario.getNombre());
            querry.setString(2, usuario.getPassword());
            ResultSet resSelect= querry.executeQuery();

            if(resSelect.next()){
                return true;
            }else{
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean resgistrarUsuario(plantilla.Usuario usuario){
        try{
            Connection conexion = conexionBD.Conexion.getConexion();

            String sql="INSERT INTO usuarios (dni,nombre,email,password) VALUES (?,?,?,?)";

            PreparedStatement querry = conexion.prepareStatement(sql);
            querry.setString(1, usuario.getDni());
            querry.setString(2, usuario.getNombre());
            querry.setString(3, usuario.getEmail());
            querry.setString(4, usuario.getPassword());
            querry.executeUpdate();
            return true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
