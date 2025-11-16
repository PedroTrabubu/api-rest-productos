package apirest.gestion.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.gestion.entidades.Categoria;
import apirest.gestion.repositorio.CategoriaRepository;

@Service
public class CategoriaImplService implements CategoriaService{

	@Autowired
	private CategoriaRepository categoriaRepository;


	@Override
	public List<Categoria> listarTodas(){
		return categoriaRepository.findAll();
	}
	@Override
	public Categoria buscarPorId(Long idCategoria) {
		return categoriaRepository.findById(idCategoria).orElse(null);
	}
	@Override
	public Categoria insertarUna(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}
	@Override
	public Categoria modificarUna(Long IdCategoria, Categoria categoria) {
		if (categoriaRepository.existsById(IdCategoria)) {
			categoria.setIdCategoria(IdCategoria);
			return categoriaRepository.save(categoria);
			
		}else {
			return null;
		}
	}
	@Override
	public void eliminar(Long idCategoria) {
	 categoriaRepository.deleteById(idCategoria);
	}
}
