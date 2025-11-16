package apirest.gestion.entidades;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//anotaciones lombok
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//Anotaciones JPA
@Entity
@Table(name = "pedidos")
public class Pedido {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pedido")
	private Long idPedido;// pk
	private LocalDate fecha;
	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private Usuario usuario; // En el enunciado pone Cliente, pero creo que se refiere a Usuario

	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
	private List<LineaPedido> lineas;
}
