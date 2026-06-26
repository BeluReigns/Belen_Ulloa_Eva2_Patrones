package cl.patrones.taller.u2.tienda.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import cl.patrones.taller.u2.tienda.service.AvisoFacade;

@Controller
public class TiendaController {

	private AvisoFacade avisoFacade;

	public TiendaController(AvisoFacade avisoFacade) {
		this.avisoFacade = avisoFacade;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("avisos", avisoFacade.getAvisosInicio());
		return "inicio";
	}

	@GetMapping("/categoria/{categoriaId}/{slug}")
	public String categoria(
			@PathVariable(name = "categoriaId") Long categoriaId,
			@PathVariable(name = "slug") String slug,
			Model model
	) {
		model.addAttribute("avisos", avisoFacade.getAvisosPorCategoria(categoriaId));
		model.addAttribute("categoria", avisoFacade.getCategoria(categoriaId));
		return "categoria";
	}

	@GetMapping("/ingresar")
	public String login() {
		return "login";
	}

	@GetMapping("/ubicacion")
	public String ubicacion() {
		return "ubicacion";
	}

	@GetMapping("/contacto")
	public String contacto() {
		return "contacto";
	}
}