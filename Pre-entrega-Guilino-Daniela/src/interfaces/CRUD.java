package interfaces;

import java.util.List;

public interface CRUD<T> {
    void create(T t);
    List<T> list();
    boolean update(int id, T t);
    boolean delete(int id);
}

