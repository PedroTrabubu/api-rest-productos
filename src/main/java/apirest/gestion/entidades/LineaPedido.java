package apirest.gestion.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//Importo anotaciones LOmbok
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
//Importo anotaciones JPA
@Entity
@Table(name="lineas_pedido")
public class LineaPedido {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name="numero_orden")
	private Long numeroOrden;//PK
	@ManyToOne
	@JoinColumn(name="id_producto")
	private Producto producto;
	
	private int cantidad;
	private double precioUnitario;
	@ManyToOne
	@JoinColumn(name="id_pedido")
	private Pedido pedido;
}
