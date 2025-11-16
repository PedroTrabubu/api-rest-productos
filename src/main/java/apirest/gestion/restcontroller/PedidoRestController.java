package apirest.gestion.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apirest.gestion.dto.UsuarioDto;
import apirest.gestion.entidades.Usuario;
import apirest.gestion.servicios.UsuarioService;

@RestController
@RequestMapping("/pedidos")
public class PedidoRestController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/clientes")
    public List<UsuarioDto> clientesConPedido() {
        List<UsuarioDto> aux = new ArrayList<>();

        //Reuso la el service de usuarios con pedidos.
        for (Usuario usuario : usuarioService.usuariosConAlgunPedido()) {
            //Convertimos a DTO para no devolver toda la entidad
            UsuarioDto dto = UsuarioDto.convertirAUsuarioDto(usuario);
            aux.add(dto);
        }

        return aux;
    }
}
