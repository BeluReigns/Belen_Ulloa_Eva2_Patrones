package cl.patrones.taller.u2.tienda.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;
import cl.patrones.taller.u2.tienda.menu.ItemMenu;
import cl.patrones.taller.u2.tienda.menu.MenuCategoria;
import cl.patrones.taller.u2.tienda.menu.MenuGrupo;
import cl.patrones.taller.u2.tienda.menu.MenuLink;

@ControllerAdvice
public class MenuControllerAdvice {

	private CategoriaService categoriaService;

	public MenuControllerAdvice(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@ModelAttribute("menu")
	public List<ItemMenu> menu() {

		List<ItemMenu> menu = new ArrayList<>();
		MenuGrupo categorias = new MenuGrupo("Categorías", "/categoria");
		Map<Long, MenuCategoria> categoriasMenu = new HashMap<>();

		for (Categoria categoria : categoriaService.getCategorias()) {
			categoriasMenu.put(categoria.getId(), new MenuCategoria(categoria));
		}

		for (Categoria categoria : categoriaService.getCategorias()) {
			MenuCategoria item = categoriasMenu.get(categoria.getId());

			if (categoria.getPadre() == null) {
				categorias.agregarHijo(item);
			} else {
				MenuCategoria padre = categoriasMenu.get(categoria.getPadre().getId());

				if (padre != null) {
					padre.agregarHijo(item);
				}
			}
		}

		menu.add(new MenuLink("Inicio", "/"));
		menu.add(categorias);
		menu.add(new MenuLink("Ubicación", "/ubicacion"));
		menu.add(new MenuLink("Contacto", "/contacto"));

		return menu;
	}
}