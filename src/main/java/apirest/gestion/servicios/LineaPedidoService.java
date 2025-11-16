package apirest.gestion.servicios;

import java.util.List;

import apirest.gestion.dto.LineaPedidoDto;

public interface LineaPedidoService {
	List<LineaPedidoDto> totalVendidoPorProducto();
}
