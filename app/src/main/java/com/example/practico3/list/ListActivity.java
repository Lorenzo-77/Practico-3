package com.example.practico3.list;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practico3.R;
import com.example.practico3.load.LoadActivity;
import com.example.practico3.list.ProductAdapter;
import com.example.practico3.model.Producto;
import com.example.practico3.viewmodel.ProductViewModel;
import com.google.android.material.navigation.NavigationView;

import java.util.List;

public class ListActivity extends AppCompatActivity {

    private ProductViewModel vm;
    private ProductAdapter adapter;

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.nav_home) {
                    finish();
                    return true;
                } else if (id == R.id.nav_cargar) {
                    startActivity(new Intent(ListActivity.this, LoadActivity.class));
                    return true;
                } else if (id == R.id.nav_listar) {

                    RecyclerView rv = findViewById(R.id.recyclerView);
                    if (rv != null) rv.scrollToPosition(0);
                    return true;
                } else if (id == R.id.nav_salir) {
                    finishAffinity();
                    return true;
                }
                return false;
            }
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        adapter = new ProductAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(ProductViewModel.class);
        vm.getProducts().observe(this, productos -> adapter.submitList(productos));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (vm != null) vm.loadProducts();
    }
}
