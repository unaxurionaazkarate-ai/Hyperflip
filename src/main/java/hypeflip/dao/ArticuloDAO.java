package hypeflip.dao;

import hypeflip.model.Articulo;

public interface ArticuloDAO {
    void añadir(Articulo articulo);
    Articulo buscarPorSKU(String sku);
    List<Articulo> listarTodos();
    
}
