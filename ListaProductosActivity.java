package com.example.elsotanodesam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ListaProductosActivity extends AppCompatActivity {

    private Button btnAgregar;
    private Button btnCerrarSesion;
    private RecyclerView recyclerView;
    private ProductoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_productos);

        btnAgregar = findViewById(R.id.btnAgregar);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        recyclerView = findViewById(R.id.recyclerProductos);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductoAdapter(
                ProductoRepository.listaProductos,
                this
        );

        recyclerView.setAdapter(adapter);

        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormularioProductoActivity.class);
            startActivity(intent);
        });

        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}