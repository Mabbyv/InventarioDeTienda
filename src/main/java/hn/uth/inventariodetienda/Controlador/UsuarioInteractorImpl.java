package hn.uth.inventariodetienda.Controlador;

import hn.uth.inventariodetienda.Data.Usuario;
import hn.uth.inventariodetienda.Modelo.UsuarioRepository;
import hn.uth.inventariodetienda.Modelo.UsuarioRepositoryImpl;

import java.util.List;

public class UsuarioInteractorImpl implements UsuarioInteractor {

    private final UsuarioRepository repo = new UsuarioRepositoryImpl();

    @Override
    public Usuario login(String user, String pass) {
        return repo.login(user, pass);
    }

    @Override
    public List<Usuario> listar() {
        return repo.listar();
    }

    @Override
    public void guardar(Usuario u) {
        repo.guardar(u);
    }

    @Override
    public void actualizar(Usuario u) {
        repo.actualizar(u);
    }

    @Override
    public void eliminar(int id) {
        repo.eliminar(id);
    }
}
