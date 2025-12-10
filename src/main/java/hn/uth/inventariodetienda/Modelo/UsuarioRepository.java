package hn.uth.inventariodetienda.Modelo;
import hn.uth.inventariodetienda.Data.Usuario;
import java.util.List;

public interface UsuarioRepository {

        Usuario login(String user, String pass);
        List<Usuario> listar();
        void guardar(Usuario u);
        void actualizar(Usuario u);
        void eliminar(int id);
    }

