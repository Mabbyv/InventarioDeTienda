package hn.uth.inventariodetienda.Beans;


import hn.uth.inventariodetienda.Controlador.ProductoInteractorImpl;
import hn.uth.inventariodetienda.Data.Producto;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.List;

@ManagedBean
@ViewScoped
public class ProductoBean {

    private Producto producto = new Producto();
    private List<Producto> lista;

    private final ProductoInteractorImpl interactor = new ProductoInteractorImpl();

    public void cargar() {
        lista = interactor.listar();
    }

    public void guardar() {
        interactor.guardar(producto);
        producto = new Producto();
        cargar();
    }

    public void actualizar() {
        interactor.actualizar(producto);
        producto = new Producto();
        cargar();
    }

    public void eliminar(int id) {
        interactor.eliminar(id);
        cargar();
    }

    public void seleccionar(Producto p) {
        this.producto = p;
    }

    // Getters y setters
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public List<Producto> getLista() { return lista; }
}
