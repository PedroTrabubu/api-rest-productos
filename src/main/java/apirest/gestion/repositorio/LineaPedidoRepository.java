package apirest.gestion.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import apirest.gestion.entidades.LineaPedido;

public interface LineaPedidoRepository extends JpaRepository<LineaPedido, Long> {

}
