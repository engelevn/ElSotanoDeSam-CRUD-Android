package com.example.elsotanodesam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FormularioProductoActivity extends AppCompatActivity {

    EditText etNombre, etPrecio;
    Button btnGuardar;

    boolean esEdicion = false;
    int posicion = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_producto);

        etNombre = findViewById(R.id.etNombre);
        etPrecio = findViewById(R.id.etPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);

        // 🔎 Detectar si viene en modo edición
        if (getIntent().hasExtra("editar")) {
            esEdicion = getIntent().getBooleanExtra("editar", false);
            posicion = getIntent().getIntExtra("posicion", -1);

            if (esEdicion && posicion != -1) {
                Producto producto = ProductoRepository.listaProductos.get(posicion);
                etNombre.setText(producto.getNombre());
                etPrecio.setText(String.valueOf(producto.getPrecio()));
            }
        }

        btnGuardar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString().trim();
            String precioTexto = etPrecio.getText().toString().trim();

            if (nombre.isEmpty() || precioTexto.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            double precio = Double.parseDouble(precioTexto);

            if (esEdicion && posicion != -1) {
                // 🔄 ACTUALIZAR
                Producto producto = ProductoRepository.listaProductos.get(posicion);
                producto.setNombre(nombre);
                producto.setPrecio(precio);

                Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show();

            } else {
                // ➕ CREAR
                Producto producto = new Producto(nombre, precio);
                ProductoRepository.listaProductos.add(producto);

                Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
}