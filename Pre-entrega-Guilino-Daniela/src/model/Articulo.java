package model;


public class Articulo extends Producto {
    private double precio;
    private Categoria categoria;


    public Articulo() { super(); }
    public Articulo(String nombre, String descripcion, double precio, Categoria categoria) {
        super(nombre, descripcion);
        this.precio = precio;
        this.categoria = categoria;
}


    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }


    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }


    @Override
    public String mostrarDetalle() {
        return getNombre() + " - " + getDescripcion() + " (" + precio + ")";
    }


    @Override
    public String toString() {
        String cat = (categoria != null) ? categoria.getNombre() : "Sin categoría";
        return "Articulo{id="+getId()+", nombre='"+getNombre()+"', descripcion='"+getDescripcion()+"', precio="+precio+", categoria="+cat+"}";
    }
}