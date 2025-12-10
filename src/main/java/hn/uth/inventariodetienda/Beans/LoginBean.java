package hn.uth.inventariodetienda.Beans;

import hn.uth.inventariodetienda.Controlador.UsuarioInteractorImpl;
import hn.uth.inventariodetienda.Data.Usuario;
import hn.uth.inventariodetienda.Modelo.SessionUtils;

import jakarta.faces.bean.ManagedBean;
import jakarta.faces.bean.SessionScoped;
import java.io.IOException;

@ManagedBean
@SessionScoped
public class LoginBean {

    private String username;
    private String password;
    private Usuario usuario;

    private final UsuarioInteractorImpl interactor = new UsuarioInteractorImpl();

    public String login() {
        usuario = interactor.login(username, password);

        if (usuario != null) {
            SessionUtils.setUser(usuario);
            return "productos?faces-redirect=true";
        }

        return null;
    }

    public void verificarSesion() throws IOException {
        if (SessionUtils.getUser() == null) {
            SessionUtils.redirect("login.xhtml");
        }
    }

    public String logout() {
        SessionUtils.invalidate();
        return "login?faces-redirect=true";
    }

    // Getters y setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Usuario getUsuario() { return usuario; }
}

