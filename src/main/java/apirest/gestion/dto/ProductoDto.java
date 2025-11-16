package apirest.gestion.dto;

import java.util.ArrayList;
import java.util.List;

import apirest.gestion.entidades.Pedido;
import apirest.gestion.entidades.Producto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ProductoDto {
	private Long idProducto;
	private String nombre;
	private double precio;
	private int stock;
	//He metido aqui el 
	public static ProductoDto convertirAPedidoDto(Producto producto) {
            ProductoDto dto = new ProductoDto();
            dto.setNombre(producto.getNombre());
            dto.setIdProducto(producto.getIdProducto());
            dto.setPrecio(producto.getPrecio());
            dto.setStock(producto.getStock());
            return dto;
	}
	
}
