package apirest.gestion.dto;

import apirest.gestion.entidades.LineaPedido;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LineaPedidoDto {
    private Long idProducto;
    private String nombre;
    private double totalVendido;
    
    public static LineaPedidoDto convertirALineaProductoDto(LineaPedido linea) {
        return LineaPedidoDto.builder()
                .idProducto(linea.getProducto().getIdProducto())
                .nombre(linea.getProducto().getNombre())
                .totalVendido(linea.getCantidad() * linea.getPrecioUnitario())
                .build();
    }
}
