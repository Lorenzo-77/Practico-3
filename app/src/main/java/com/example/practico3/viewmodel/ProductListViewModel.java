package com.example.practico3.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico3.data.ProductRepository;
import com.example.practico3.model.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductListViewModel extends ViewModel {

    private final MutableLiveData<List<Producto>> products = new MutableLiveData<>();

    public LiveData<List<Producto>> getProducts() {
        return products;
    }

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
}
