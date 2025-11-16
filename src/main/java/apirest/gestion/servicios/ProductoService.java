package apirest.gestion.servicios;

import java.util.List;
import apirest.gestion.entidades.Producto;

public interface ProductoService {
    List<Producto> listarTodos();
    Producto buscarPorId(Long idProducto);
    Producto insertarUno(Producto producto);
    Producto modificarUno(Long idProducto, Producto producto);
    void eliminar(Long idProducto);
    
    List<Producto> buscarPorStockMenorQue(int stock);
    List<Producto> buscarPorCategoria(Long idCategoria);

}
