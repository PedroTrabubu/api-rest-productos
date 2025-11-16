package apirest.gestion.dto;

import apirest.gestion.entidades.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioDto {
	//Voy a mostrar solo los datos del id usuario y el nombre
    private Long idUsuario;
    private String nombre;
    //Metodo estatico, convierto usuario en usuariodto:
    public static UsuarioDto convertirAUsuarioDto(Usuario usuario) {
    	UsuarioDto dto = new UsuarioDto();
    	dto.setIdUsuario(usuario.getIdUsuario());
    	dto.setNombre(usuario.getNombre());
    	return dto;
    	
    }
}
