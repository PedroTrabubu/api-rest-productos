package apirest.gestion.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
//Meto lombok
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//Anotaciones JPA
@Entity
@Table(name="categorias")
public class Categoria {
	@Id
	@Column(name="id_categoria")
	private Long idCategoria;
	private String nombre, descripcion;
}
