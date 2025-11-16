package apirest.gestion.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import apirest.gestion.dto.ProductoDto;
import apirest.gestion.entidades.Producto;
import apirest.gestion.servicios.ProductoService;

@RestController
public class ProductoRestController {

    @Autowired
    private ProductoService productoService;
    
    @GetMapping("/productos")//Podría haber hecho un requestMapping pero me he dado cuenta cuando lo tenía desarrollado
    public List<Producto> todos(){//Vamos a mostrar toda la informacion.
    	return productoService.listarTodos();
    }
    @GetMapping("/dto/productos")
    public List<ProductoDto> todosConDto() {
        List<ProductoDto> aux = new ArrayList<>();

        for (Producto producto : productoService.listarTodos()) {
            //Usamos el metodo estático que hice en ProductoDto.java
            ProductoDto productoDto = ProductoDto.convertirAPedidoDto(producto);
            aux.add(productoDto);
        }

        return aux;
    }


    @GetMapping("/productos/{idProducto}")
    public Producto leerProducto(@PathVariable Long idProducto) {
        return productoService.buscarPorId(idProducto);
    }

    @PostMapping("/productos")
    public ResponseEntity<?> insertarUno(@RequestBody Producto producto) {
    	if (productoService.insertarUno(producto)!=null) {
    		return new ResponseEntity<Producto>(producto,HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("No se ha podido crear. Error: " + HttpStatus.BAD_REQUEST,HttpStatus.BAD_REQUEST);
		}
        
    }

    @PutMapping("/productos/{idProducto}")
    public ResponseEntity<?> modificar(@PathVariable Long idProducto, @RequestBody Producto producto) {
    	if (productoService.modificarUno(idProducto, producto)!=null) {
    		return new ResponseEntity<Producto>(producto,HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("No se ha podido crear. Error: " + HttpStatus.BAD_REQUEST,HttpStatus.BAD_REQUEST);
		}
    }

    @DeleteMapping("/productos/{idProducto}")
    public void eliminar(@PathVariable Long idProducto) {
        productoService.eliminar(idProducto);
    }
    @GetMapping("/productos/por-categoria/{idCategoria}")
    public List<Producto> productosPorCategoria(@PathVariable Long idCategoria) {
        return productoService.buscarPorCategoria(idCategoria);
    }
    @GetMapping("/productos/stock-menor/{stock}")
    public List<Producto> productosConStockMenor(@PathVariable int stock) {
        return productoService.buscarPorStockMenorQue(stock);
    }

}

