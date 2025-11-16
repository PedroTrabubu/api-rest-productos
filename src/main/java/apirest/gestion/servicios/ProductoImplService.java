package apirest.gestion.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import apirest.gestion.entidades.Producto;
import apirest.gestion.repositorio.ProductoRepository;

@Service
public class ProductoImplService implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto buscarPorId(Long idProducto) {
        return productoRepository.findById(idProducto).orElse(null);
    }

    @Override
    public Producto insertarUno(Producto producto) {
    	//Segun la clase 9, las excepciones en jdbc se producen durante la ejecución. No hay warnings pero es buena práctica capturar las posibles excepciones
    	try {
    		return productoRepository.save(producto);
		} catch (Exception e) {
			System.out.println("Error al insertar. El error es: "+ e.getMessage());
			return null;
		}
        
    }

    @Override
    public Producto modificarUno(Long idProducto, Producto producto) {
    	if (productoRepository.existsById(idProducto)) {
			return productoRepository.save(producto);
		}else {
			return null;
		}
    }

    @Override
    public void eliminar(Long idProducto) {
        if (productoRepository.existsById(idProducto)) {
            try {
                productoRepository.deleteById(idProducto);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("El producto con ID " + idProducto + " no existe.");
        }
    }
    @Override
    public List<Producto> buscarPorCategoria(Long idCategoria) {
        return productoRepository.findByCategoria_IdCategoria(idCategoria);
    }
    @Override
    public List<Producto> buscarPorStockMenorQue(int stock) {
        return productoRepository.findByStockLessThan(stock);
    }

}
