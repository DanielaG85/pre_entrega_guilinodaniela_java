package service;

import interfaces.CRUD;
import java.util.ArrayList;
import java.util.List;
import model.*;


public class CategoriaService implements CRUD<Categoria> {
    private final List<Categoria> categorias = new ArrayList<>();
    private int nextId = 1;


    @Override
    public void create(Categoria c) {
        c.setId(nextId++);
        categorias.add(c);
    }


    @Override
    public List<Categoria> list() { return new ArrayList<>(categorias); }


    @Override
    public boolean update(int id, Categoria c) {
        Categoria found = findByIdInternal(id);
        if (found == null) return false;
        found.setNombre(c.getNombre());
        return true;
    }


    @Override
    public boolean delete(int id) {
        Categoria f = findByIdInternal(id);
        if (f == null) return false;
        return categorias.remove(f);
    }


    public Categoria findById(int id) { return findByIdInternal(id); }


    private Categoria findByIdInternal(int id) {
        for (Categoria c : categorias) if (c.getId() == id) return c;
        return null;
    }
}
