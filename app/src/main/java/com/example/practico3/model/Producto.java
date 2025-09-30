package com.example.practico3.model;

public class Producto {
    private final String codigo;
    private final String descripcion;
    private final double precio;

    public Producto(String codigo, String descripcion, double precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto p = (Producto) o;
        return codigo.equals(p.codigo) &&
                descripcion.equals(p.descripcion) &&
                Double.compare(precio, p.precio) == 0;
    }

    @Override
    public int hashCode() {
        int result = codigo.hashCode();
        result = 31 * result + descripcion.hashCode();
        long temp = Double.doubleToLongBits(precio);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        return result;
    }
}