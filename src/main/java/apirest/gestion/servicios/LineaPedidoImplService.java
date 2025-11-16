package apirest.gestion.servicios;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.gestion.dto.LineaPedidoDto;
import apirest.gestion.entidades.LineaPedido;
import apirest.gestion.repositorio.LineaPedidoRepository;
import apirest.gestion.repositorio.UsuarioRepository;
@Service
public class LineaPedidoImplService implements LineaPedidoService{
	@Autowired
    private LineaPedidoRepository lineaPedidoRepository;
	@Override
	public List<LineaPedidoDto> totalVendidoPorProducto() {
	    List<LineaPedido> lineas = lineaPedidoRepository.findAll();
	    List<LineaPedidoDto> aux = new ArrayList<>();

	    for (LineaPedido linea : lineas) {
	        aux.add(LineaPedidoDto.convertirALineaProductoDto(linea));
	    }

	    return aux;
	}

}
