package hypeflip.ejemplos;

import java.time.LocalDate;

import hypeflip.dao.ArticuloDAO;
import hypeflip.dao.ArticuloDAOMemoria;
import hypeflip.dao.CategoriaDAO;
import hypeflip.dao.CategoriaDAOMemoria;
import hypeflip.model.Articulo;
import hypeflip.model.Categoria;
import hypeflip.model.EstadoArticulo;

public class PruebaDAO {
    public static void main(String[] args) {
        CategoriaDAO categoriaDAO = new CategoriaDAOMemoria();
        categoriaDAO.añadir(new Categoria(1,"Zapatillas"));
        categoriaDAO.añadir(new Categoria(2,"Ropa"));
        ArticuloDAO articuloDAO = new ArticuloDAOMemoria();
        articuloDAO.añadir(new Articulo("zapa-nike", "Zapatillas Nike", "Nike",
            75.5, LocalDate.now(), 
            EstadoArticulo.STOCK, categoriaDAO.buscarPorId(1)));
        articuloDAO.añadir(new Articulo("cami-boss", "Camisa Boss", "Boss",
            96, LocalDate.of(2026, 10,20), 
            EstadoArticulo.SOLD, categoriaDAO.buscarPorId(2)));

        //System.out.println(articuloDAO.buscarPorSKU("cami-boss"));
        //System.out.println(articuloDAO.buscarPorSKU("cami-boss2"));

        /*Articulo boss = articuloDAO.buscarPorSKU("cami-boss");
        boss.setPrecioAdquisicion(120);
        if (articuloDAO.actualizar(boss)){
            System.out.println("Actualizado %s".formatted(articuloDAO.buscarPorSKU("cami-boss")));
        } else {
            System.out.println("No existe ningún artículo con ese sku.");
        }
        articuloDAO.eliminar("cami-boss");
        System.out.println(articuloDAO.buscarPorSKU("cami-boss"));*/
        
    }
}
