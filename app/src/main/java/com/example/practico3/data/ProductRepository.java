package com.example.practico3.data;

import com.example.practico3.MainActivity;
import com.example.practico3.model.Producto;

import java.util.List;

public class ProductRepository {
    public static List<Producto> getAll() {
        return MainActivity.products;
    }

    public static boolean add(Producto p) {
        boolean exists = false;
        for (Producto prod : MainActivity.products) {
            if (prod.getCodigo().equalsIgnoreCase(p.getCodigo())) {
                exists = true;
                break;
            }
        }
        if (exists) return false;
        MainActivity.products.add(p);
        return true;
    }

    public static void clearAll() {
        MainActivity.products.clear();
    }
}