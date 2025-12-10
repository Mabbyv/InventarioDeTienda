package hn.uth.inventariodetienda.Beans;


import hn.uth.inventariodetienda.Controlador.UsuarioInteractorImpl;
import hn.uth.inventariodetienda.Data.Usuario;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.List;

@ManagedBean
@ViewScoped
public class UsuarioBean {

    private Usuario usuario = new Usuario();
    private List<Usuario> lista;

    private final UsuarioInteractorImpl interactor = new UsuarioInteractorImpl();

    public void cargar() {
        lista = interactor.listar();
    }

    public void guardar() {
        interactor.guardar(usuario);
        usuario = new Usuario();
        cargar();
    }

    public void actualizar() {
        interactor.actualizar(usuario);
        usuario = new Usuario();
        cargar();
    }

    public void eliminar(int id) {
        interactor.eliminar(id);
        cargar();
    }

    // Getters y setters
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public List<Usuario> getLista() { return lista; }
}
