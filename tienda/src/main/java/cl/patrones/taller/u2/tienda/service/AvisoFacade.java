package cl.patrones.taller.u2.tienda.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.service.BodegajeService;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;
import cl.patrones.taller.u2.catalogo.service.ClasificacionService;
import cl.patrones.taller.u2.tienda.adapter.ProductoAvisoAdapter;

@Service
public class AvisoFacade {

	private BodegajeService bodegajeService;
	private CategoriaService categoriaService;
	private ClasificacionService clasificacionService;

	public AvisoFacade(
			BodegajeService bodegajeService,
			CategoriaService categoriaService,
			ClasificacionService clasificacionService) {
		this.bodegajeService = bodegajeService;
		this.categoriaService = categoriaService;
		this.clasificacionService = clasificacionService;
	}

	public List<Aviso> getAvisosInicio() {
		return bodegajeService.getProductos()
				.stream()
				.map(this::crearAviso)
				.filter(Objects::nonNull)
				.toList();
	}

	public List<Aviso> getAvisosPorCategoria(Long categoriaId) {
		String[] skus = clasificacionService.getClasificacionesPorCategoria(categoriaId)
				.stream()
				.map(clasificacion -> clasificacion.getSku())
				.toArray(String[]::new);

		return bodegajeService.getProductosBySku(skus)
				.stream()
				.map(this::crearAviso)
				.filter(Objects::nonNull)
				.toList();
	}

	private Aviso crearAviso(Producto producto) {
		return clasificacionService.getClasificacionPorSku(producto.getSku())
				.map(clasificacion -> new ProductoAvisoAdapter(producto, clasificacion.getCategoria()))
				.orElse(null);
	}

	public Categoria getCategoria(Long categoriaId) {
		return categoriaService.getCategoriaPorId(categoriaId).orElse(null);
	}
}