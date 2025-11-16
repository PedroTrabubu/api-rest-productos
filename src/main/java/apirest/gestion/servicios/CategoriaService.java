package apirest.gestion.servicios;

import java.util.List;

import apirest.gestion.entidades.Categoria;

public interface CategoriaService {
	List<Categoria> listarTodas();
	Categoria buscarPorId(Long idCategoria);
	Categoria insertarUna(Categoria categoria);
	Categoria modificarUna(Long idCategoria,Categoria categoria);
	void eliminar(Long idCategoria);
	

}
