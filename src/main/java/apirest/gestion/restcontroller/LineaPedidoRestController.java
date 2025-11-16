package apirest.gestion.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.gestion.dto.LineaPedidoDto;
import apirest.gestion.servicios.LineaPedidoService;

@RestController
public class LineaPedidoRestController {

    @Autowired
    private LineaPedidoService lineaPedidoService;

    @GetMapping("/lineapedido/venta-productos")
    public List<LineaPedidoDto> totalVendidoPorProducto() {
        List<LineaPedidoDto> aux = new ArrayList<>();

        for (LineaPedidoDto lineaDto : lineaPedidoService.totalVendidoPorProducto()) {
            aux.add(lineaDto);
        }

        return aux;
    }
}
