package cl.patrones.taller.u2.tienda.menu;

import java.util.ArrayList;
import java.util.List;

import cl.patrones.taller.u2.tienda.menu.util.Slugger;

public class MenuGrupo implements ItemMenu {

	private String texto;
	private String enlace;
	private List<ItemMenu> hijos = new ArrayList<>();

	public MenuGrupo(String texto, String enlace) {
		this.texto = texto;
		this.enlace = enlace;
	}

	public void agregarHijo(ItemMenu hijo) {
		hijos.add(hijo);
	}

	@Override
	public String getTexto() {
		return texto;
	}

	@Override
	public String getSlug() {
		return Slugger.toSlug(texto);
	}

	@Override
	public String getEnlace() {
		return enlace;
	}

	@Override
	public boolean tieneHijos() {
		return !hijos.isEmpty();
	}

	@Override
	public List<? extends ItemMenu> getHijos() {
		return hijos;
	}
}