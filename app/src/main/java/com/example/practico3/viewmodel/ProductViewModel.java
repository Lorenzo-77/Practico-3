package com.example.practico3.viewmodel;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico3.data.ProductRepository;
import com.example.practico3.model.Producto;
import com.example.practico3.util.Event;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductViewModel extends ViewModel {

    public static abstract class AddResult {
        public static final class Success extends AddResult {}
        public static final class Error extends AddResult {
            public final String field;
            public final String message;
            public Error(String field, String message) { this.field = field; this.message = message; }
        }
    }

    private final MutableLiveData<List<Producto>> products = new MutableLiveData<>();
    private final MutableLiveData<Event<AddResult>> addResult = new MutableLiveData<>();

    public ProductViewModel() {
        loadProducts();
    }

    public LiveData<List<Producto>> getProducts() { return products; }
    public LiveData<Event<AddResult>> getAddResult() { return addResult; }

    public void loadProducts() {
        List<Producto> list = new ArrayList<>(ProductRepository.getAll());
        Collections.sort(list, new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return p1.getDescripcion().toLowerCase().compareTo(p2.getDescripcion().toLowerCase());
            }
        });
        products.setValue(list);
    }

    public void addProduct(String codigo, String descripcion, String precioStr) {
        if (codigo == null || codigo.trim().isEmpty()) {
            addResult.setValue(new Event<>(new AddResult.Error("codigo", "Código vacío")));
            return;
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            addResult.setValue(new Event<>(new AddResult.Error("descripcion", "Descripción vacía")));
            return;
        }
        if (precioStr == null || precioStr.trim().isEmpty()) {
            addResult.setValue(new Event<>(new AddResult.Error("precio", "Precio vacío")));
            return;
        }

        String normalized = precioStr.replace(',', '.').trim();
        Double precio = null;
        try {
            precio = Double.parseDouble(normalized);
        } catch (NumberFormatException e) {
        }
        if (precio == null || precio <= 0.0) {
            addResult.setValue(new Event<>(new AddResult.Error("precio", "Precio inválido")));
            return;
        }

        Producto p = new Producto(codigo.trim(), descripcion.trim(), precio);
        boolean added = ProductRepository.add(p);
        if (!added) {
            addResult.setValue(new Event<>(new AddResult.Error("codigo", "Código duplicado")));
            return;
        }

        loadProducts();
        addResult.setValue(new Event<>(new AddResult.Success()));
    }
}