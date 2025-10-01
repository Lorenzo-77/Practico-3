package com.example.practico3.load;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.practico3.R;
import com.example.practico3.viewmodel.ProductLoadViewModel;
import com.example.practico3.viewmodel.ProductLoadViewModel.AddResult;

public class LoadActivity extends AppCompatActivity {
    private static final String TAG = "LoadActivity";
    private ProductLoadViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load);

        final EditText etCodigo = findViewById(R.id.etCodigo);
        final EditText etDescripcion = findViewById(R.id.etDescripcion);
        final EditText etPrecio = findViewById(R.id.etPrecio);
        final Button btnGuardar = findViewById(R.id.btnGuardar);
        final Button btnCancelar = findViewById(R.id.btnCancelar);

        if (etCodigo == null || etDescripcion == null || etPrecio == null || btnGuardar == null || btnCancelar == null) {
            Log.e(TAG, "Views null en activity_load.xml - revisar ids");
            Toast.makeText(this, "Error: falta un elemento del layout (ver Logcat)", Toast.LENGTH_LONG).show();
            return;
        }

        // Asignamos al campo (no declarar otra variable local)
        vm = new ViewModelProvider(this).get(ProductLoadViewModel.class);

        vm.getAddResult().observe(this, event -> {
            AddResult res = event == null ? null : event.getContentIfNotHandled();
            if (res == null) return;
            if (res instanceof AddResult.Success) {
                Toast.makeText(LoadActivity.this, "Producto agregado", Toast.LENGTH_SHORT).show();
                etCodigo.setText("");
                etDescripcion.setText("");
                etPrecio.setText("");
            } else if (res instanceof AddResult.Error) {
                AddResult.Error err = (AddResult.Error) res;
                if ("codigo".equals(err.field)) etCodigo.setError(err.message);
                else if ("descripcion".equals(err.field)) etDescripcion.setError(err.message);
                else if ("precio".equals(err.field)) etPrecio.setError(err.message);
                else Toast.makeText(LoadActivity.this, err.message, Toast.LENGTH_SHORT).show();
            }
        });

        btnGuardar.setOnClickListener(v -> {
            try {
                vm.addProduct(
                        etCodigo.getText().toString(),
                        etDescripcion.getText().toString(),
                        etPrecio.getText().toString()
                );
            } catch (Exception ex) {
                Log.e(TAG, "Error al llamar addProduct", ex);
                Toast.makeText(LoadActivity.this, "Error guardando producto (ver Logcat)", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}
