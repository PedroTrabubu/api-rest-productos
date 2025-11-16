package apirest.gestion.restcontroller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.gestion.dto.ProductoDto;
import apirest.gestion.dto.UsuarioDto;
import apirest.gestion.entidades.Producto;
import apirest.gestion.entidades.Usuario;
import apirest.gestion.servicios.UsuarioService;

@RestController
@RequestMapping("/clientes")
public class UsuarioRestController {
	@Autowired
	private UsuarioService usuarioService;
	
	@GetMapping("/todos")
	public List<Usuario> findAll(){
		return usuarioService.findAll();
	}
	
    @GetMapping("/por-email/{texto}")
    public List<Usuario> buscarPorEmail(@PathVariable String texto) {
        return usuarioService.buscarClientesPorEmail(texto);
    }
    //Usuario con algun pedido 
    //Si hago esto pasa el objeto y toda la informacion. Mas de 400 lineas
   /* @GetMapping("/algun-pedido")
    public List<Usuario> clientesConPedidos() {
        return usuarioService.usuariosConAlgunPedido();
    }*/
    //Lo he realizado con un la información de usuario y nombre
    @GetMapping("/algun-pedido")
    public List<UsuarioDto> clientesConPedido() {
        List<UsuarioDto> aux = new ArrayList<>();

        for (Usuario usuario : usuarioService.usuariosConAlgunPedido()) {
            //Usamos el metodo estático que hice en UsuarioDto.java
            UsuarioDto usuarioDto = UsuarioDto.convertirAUsuarioDto(usuario);
            aux.add(usuarioDto);
        }

        return aux;
    }
    @GetMapping("/despues-fecha/{fechaSeleccionada}")
    public List<Usuario> usuariosRegistradosDespues(@PathVariable String fechaSeleccionada) {
        LocalDate fecha = LocalDate.parse(fechaSeleccionada); // convierto el String a LocalDate
        return usuarioService.usuariosRegistradosDespues(fecha);
    }


}
