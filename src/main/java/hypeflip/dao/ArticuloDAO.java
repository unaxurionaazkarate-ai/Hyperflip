package hypeflip.dao;

import java.util.List;

import hypeflip.model.Articulo;

public interface ArticuloDAO {
    void añadir(Articulo articulo);
    Articulo buscarPorSKU(String sku);
    List<Articulo> listarTodos();
    boolean actualizar(Articulo articulo);
    boolean eliminar(String sku);
    
}
