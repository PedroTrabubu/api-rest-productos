package apirest.gestion.restcontroller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import apirest.gestion.entidades.Categoria;
import apirest.gestion.repositorio.CategoriaRepository;
import apirest.gestion.servicios.CategoriaService;
@RestController
public class CategoriaRestController {
	@Autowired
	private CategoriaService categoriaService;

	@GetMapping("/categorias")
	public List<Categoria> todos() {
		return categoriaService.listarTodas();
	}
	@GetMapping("/categorias/{idCategoria}")
	public Categoria leerCategoria(@PathVariable Long idCategoria) {
		return categoriaService.buscarPorId(idCategoria);
	}
	//Aunque no venga en la actividad vamos a probar un response entity para comprobar el estado con el que responde. Me he basado en el ejemplo de la clase 8
	@GetMapping("/res/categorias/{idCategoria}")
	public ResponseEntity<?> leerCategoriaConRes(@PathVariable Long idCategoria) {
		if (categoriaService.buscarPorId(idCategoria) != null) {
			Categoria categoria = categoriaService.buscarPorId(idCategoria);
			return new ResponseEntity<Categoria>(categoria,HttpStatusCode.valueOf(200));
		}else {
			return new ResponseEntity<String>("La categoria no existe." , HttpStatusCode.valueOf(404));
		}
	}
	@PostMapping("/categorias")
	public Categoria añadirCategoria(@RequestBody Categoria idCategoria) {
		return categoriaService.insertarUna(idCategoria);
	}
	@PutMapping("/categorias/{idCategoria}")
	public Categoria modificar(@PathVariable Long idCategoria, @RequestBody Categoria categoria) {
		return categoriaService.modificarUna(idCategoria, categoria);
	}
	@DeleteMapping("/categorias/{idCategoria}")
	public void eliminar(@PathVariable Long idCategoria) {
		categoriaService.eliminar(idCategoria);
	}
}

