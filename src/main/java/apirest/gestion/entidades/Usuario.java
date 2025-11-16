package apirest.gestion.entidades;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
//Primero anotaciones de Lombok
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//Anotaciones de JPA
@Entity
@Table(name="usuarios")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_usuario")
	private Long idUsuario; //PK
	private String nombre;
	private String email;
	private String password;
	private int enabled;
	private String rol;
	
	@Column(name="fecha_registro") //Meto el column porque fechaRegistro es diferente a lo que se indica en SQL que es fecha_registro
	private LocalDate fechaRegistro;
	
    @OneToMany(mappedBy = "usuario") //Un usuario puede tener muchos pedidos, Mapeo usuario
    private List<Pedido> pedidos;
}
