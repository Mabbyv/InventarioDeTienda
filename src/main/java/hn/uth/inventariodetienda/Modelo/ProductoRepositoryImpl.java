package hn.uth.inventariodetienda.Modelo;

import hn.uth.inventariodetienda.Data.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryImpl implements ProductoRepository{


    @Override
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCTOS";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("ID"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setPrecio(rs.getDouble("PRECIO"));
                p.setStock(rs.getInt("STOCK"));
                p.setImagen(rs.getString("IMAGEN"));
                lista.add(p);
            }

        } catch (Exception e) { e.printStackTrace(); }

        return lista;
    }

    @Override
    public void guardar(Producto p) {
        String sql = "INSERT INTO PRODUCTOS (NOMBRE, PRECIO, STOCK, IMAGEN) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getImagen());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void actualizar(Producto p) {
        String sql = "UPDATE PRODUCTOS SET NOMBRE=?, PRECIO=?, STOCK=?, IMAGEN=? WHERE ID=?";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getImagen());
            ps.setInt(5, p.getId());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM PRODUCTOS WHERE ID=?";

        try (Connection con = DatabaseClient.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}

