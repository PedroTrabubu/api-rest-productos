package apirest.gestion.servicios;

import java.time.LocalDate;
import java.util.List;

import apirest.gestion.entidades.Usuario;

public interface UsuarioService {
    List<Usuario> findAll(); //Obtener todos los usuarios
    List<Usuario> buscarClientesPorEmail(String texto); //Buscar clientes por email
    List<Usuario> usuariosConAlgunPedido(); //Clientes con algun pedido
    List<Usuario> usuariosRegistradosDespues(LocalDate fechaSeleccionada); //Buscar clientes por email

}
