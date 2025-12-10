package hn.uth.inventariodetienda.Modelo;

public class ProductoRepository {
}
package hn.uth.inventariodetienda.Controlador;

import hn.uth.inventariodetienda.Data.Producto;
import hn.uth.inventariodetienda.Modelo.ProductoRepository;
import hn.uth.inventariodetienda.Modelo.ProductoRepositoryImpl;

import java.util.List;

public class ProductoInteractorImpl implements ProductoInteractor {

    private final ProductoRepository repo = new ProductoRepositoryImpl();

    @Override
    public List<Producto> listar() {
        return repo.listar();
    }

    @Override
    public void guardar(Producto p) {
        repo.guardar(p);
    }

    @Override
    public void actualizar(Producto p) {
        repo.actualizar(p);
    }

    @Override
    public void eliminar(int id) {
        repo.eliminar(id);
    }
}
