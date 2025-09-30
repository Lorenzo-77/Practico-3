package com.example.practico3;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.practico3.load.LoadActivity;
import com.example.practico3.list.ListActivity;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    public static final java.util.ArrayList<com.example.practico3.model.Producto> products = new java.util.ArrayList<>();

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                drawerLayout.closeDrawers();

                if (id == R.id.nav_home) {
                    // ya estamos en home
                    return true;
                } else if (id == R.id.nav_cargar) {
                    startActivity(new Intent(MainActivity.this, LoadActivity.class));
                    return true;
                } else if (id == R.id.nav_listar) {
                    startActivity(new Intent(MainActivity.this, ListActivity.class));
                    return true;
                } else if (id == R.id.nav_salir) {
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Salir")
                            .setMessage("¿Desea cerrar la aplicación?")
                            .setPositiveButton("Sí", (d, w) -> finishAffinity())
                            .setNegativeButton("No", null)
                            .show();
                    return true;
                }

                return false;
            }
        });

    }
}
