package apirest.gestion.repositorio;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import apirest.gestion.entidades.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByRolAndEmailContaining(String rol, String texto);
    @Query("SELECT DISTINCT u FROM Usuario u JOIN u.pedidos p WHERE u.rol = 'CLIENTE'")
    List<Usuario> findClientesConPedidos();
    List<Usuario> findByRolAndFechaRegistroAfter(String rol, LocalDate fechaRegistro);
}
