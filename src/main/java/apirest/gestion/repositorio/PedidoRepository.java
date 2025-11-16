package apirest.gestion.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import apirest.gestion.entidades.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{

}
