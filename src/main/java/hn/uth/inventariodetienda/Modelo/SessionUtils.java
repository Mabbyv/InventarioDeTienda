package hn.uth.inventariodetienda.Modelo;

import hn.uth.inventariodetienda.Data.Usuario;

import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class SessionUtils {

    public static HttpSession getSession() {
        return (HttpSession) FacesContext.getCurrentInstance()
                .getExternalContext().getSession(true);
    }

    public static void setUser(Usuario u) {
        getSession().setAttribute("usuario", u);
    }

    public static Usuario getUser() {
        return (Usuario) getSession().getAttribute("usuario");
    }

    public static void invalidate() {
        getSession().invalidate();
    }

    public static void redirect(String page) throws IOException {
        FacesContext.getCurrentInstance().getExternalContext().redirect(page);
    }
}
