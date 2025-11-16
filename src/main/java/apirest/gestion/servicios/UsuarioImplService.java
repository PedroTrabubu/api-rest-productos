package apirest.gestion.servicios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.gestion.entidades.Usuario;
import apirest.gestion.repositorio.UsuarioRepository;

@Service
public class UsuarioImplService implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public List<Usuario> buscarClientesPorEmail(String texto) {
        return usuarioRepository.findByRolAndEmailContaining("CLIENTE", texto);
    }
    @Override
    public List<Usuario> usuariosConAlgunPedido() {
        return usuarioRepository.findClientesConPedidos();
    }
    @Override
    public List<Usuario> usuariosRegistradosDespues(LocalDate fecha) {
        return usuarioRepository.findByRolAndFechaRegistroAfter("CLIENTE", fecha);
    }
    
}
