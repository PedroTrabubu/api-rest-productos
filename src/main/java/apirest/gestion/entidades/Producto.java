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

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
//Anotaciones JPA
@Entity
@Table(name="productos")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_producto")
	private Long idProducto;//PK
	private String nombre;
	private double precio;
	
	private int stock;
	@ManyToOne
	@JoinColumn(name="id_categoria") //Meto joincolumn porque es clave foranea
	private Categoria categoria;

}
