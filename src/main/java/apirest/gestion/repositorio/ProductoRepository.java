package apirest.gestion.repositorio;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.gestion.entidades.Producto;


public interface ProductoRepository extends JpaRepository<Producto, Long> {
	List<Producto> findByStockLessThan(int Stock);
	List<Producto> findByCategoria_IdCategoria(Long idCategoria);
}