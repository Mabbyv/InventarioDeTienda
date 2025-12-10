package hn.uth.inventariodetienda.Modelo;

import hn.uth.inventariodetienda.Data.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryImpl implements UsuarioRepository{
}

    @Override
    public Usuario Login(String user, String pass) {
        String sql = "SELECT * FROM USUARIOS WHERE USERNAME=? AND PASSWORD=?";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("ID"));
                u.setNombre(rs.getString("NOMBRE"));
                u.setUsername(rs.getString("USERNAME"));
                return u;
            }
        } catch (Exception e) { e.printStackTrace(); }

        return null;
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM USUARIOS";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("ID"));
                u.setNombre(rs.getString("NOMBRE"));
                u.setUsername(rs.getString("USERNAME"));
                lista.add(u);
            }
        } catch (Exception e) { e.printStackTrace(); }

        return lista;
    }

    @Override
    public void guardar(Usuario u) {
        String sql = "INSERT INTO USUARIOS (USERNAME, PASSWORD, NOMBRE) VALUES (?, ?, ?)";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getNombre());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void actualizar(Usuario u) {
        String sql = "UPDATE USUARIOS SET USERNAME=?, PASSWORD=?, NOMBRE=? WHERE ID=?";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getNombre());
            ps.setInt(4, u.getId());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM USUARIOS WHERE ID=?";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}

