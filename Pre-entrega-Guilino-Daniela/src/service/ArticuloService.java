package service;

import interfaces.CRUD;
import java.util.ArrayList;
import java.util.List;
import model.*;


public class ArticuloService implements CRUD<Articulo> {
    private final List<Articulo> articulos = new ArrayList<>();
    private int nextId = 1;
    private CategoriaService categoriaService;


    public void setCategoriaService(CategoriaService cs) { this.categoriaService = cs; }


    @Override
    public void create(Articulo a) {
        a.setId(nextId++);
        articulos.add(a);
    }


    @Override
    public List<Articulo> list() { return new ArrayList<>(articulos); }


    @Override
    public boolean update(int id, Articulo a) {
        Articulo found = findByIdInternal(id);
        if (found == null) return false;
        found.setNombre(a.getNombre());
        found.setDescripcion(a.getDescripcion());
        found.setPrecio(a.getPrecio());
        found.setCategoria(a.getCategoria());
        return true;
    }


    @Override
    public boolean delete(int id) {
        Articulo f = findByIdInternal(id);
        if (f == null) return false;
        return articulos.remove(f);
    }


    public Articulo findById(int id) { return findByIdInternal(id); }


    private Articulo findByIdInternal(int id) {
        for (Articulo a : articulos) if (a.getId() == id) return a;
        return null;
    }


    public boolean existsWithCategoria(int categoriaId) {
        for (Articulo a : articulos) if (a.getCategoria() != null && a.getCategoria().getId() == categoriaId) return true;
        return false;
    }
}
