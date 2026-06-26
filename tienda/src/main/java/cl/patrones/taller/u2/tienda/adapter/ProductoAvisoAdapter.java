package cl.patrones.taller.u2.tienda.adapter;

import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.domain.Stock;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;

public class ProductoAvisoAdapter extends Aviso {

	public ProductoAvisoAdapter(Producto producto, Categoria categoria) {
		setSku(producto.getSku());
		setTitulo(producto.getNombre());
		setImagen(producto.getImagen());
		setPrecio(Math.round(producto.getCosto() * 1.3));
		setStock(producto.getStocks().stream().mapToInt(Stock::getCantidad).sum());
		setCategoria(categoria);
	}
}