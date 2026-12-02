package com.example.listadelacompra;

import android.os.Bundle;
import android.view.View;
import android.view.Menu;
import android.view.ContextMenu;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerProductos;
    EditText edtCantidad;
    Button btnAgregar, btnIdioma;
    ListView listView;
    TextView txtTitulo;

    ArrayList<items> lista;
    ArrayList<items> productos;

    ShoppingListAdapter adapter;
    SpinnerAdapter spinnerAdapter;

    boolean ingles = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerProductos = findViewById(R.id.spinnerProductos);
        edtCantidad = findViewById(R.id.edtCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnIdioma = findViewById(R.id.btnIdioma);
        listView = findViewById(R.id.listView);
        txtTitulo = findViewById(R.id.txtTitulo);

        lista = new ArrayList<items>();
        productos = new ArrayList<items>();

        // Productos del Spinner
        productos.add(new items("Leche", "Milk", "1",
                R.drawable.leche));

        productos.add(new items("Pan", "Bread", "1",
                R.drawable.pan));

        productos.add(new items("Huevos", "Eggs", "1",
                R.drawable.huevos));

        productos.add(new items("Manzanas", "Apples", "1",
                R.drawable.manzanas));

        productos.add(new items("Agua", "Water", "1",
                R.drawable.agua));

        // Configurar Spinner
        spinnerAdapter = new SpinnerAdapter(this, productos);
        spinnerProductos.setAdapter(spinnerAdapter);

        // Configurar ListView
        adapter = new ShoppingListAdapter(this, lista);
        listView.setAdapter(adapter);

        // Activar menú contextual
        registerForContextMenu(listView);

        // Botón añadir
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anadirProducto();
            }
        });

        // Botón cambiar idioma
        btnIdioma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ingles = !ingles;

                if (ingles) {
                    txtTitulo.setText("Shopping List");
                    edtCantidad.setHint("Quantity");
                    btnAgregar.setText("Add product");
                    btnIdioma.setText("Español");
                } else {
                    txtTitulo.setText("Lista de la compra");
                    edtCantidad.setHint("Cantidad");
                    btnAgregar.setText("Añadir artículo");
                    btnIdioma.setText("English");
                }

                adapter.cambiarIdioma(ingles);
                spinnerAdapter.cambiarIdioma(ingles);
            }
        });
    }

    // Método para añadir productos
    private void anadirProducto() {

        String cantidad = edtCantidad.getText().toString().trim();

        if (cantidad.isEmpty()) {

            if (ingles) {
                Toast.makeText(this, "Enter a quantity",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Introduce una cantidad",
                        Toast.LENGTH_SHORT).show();
            }

            return;
        }

        items seleccionado = (items) spinnerProductos.getSelectedItem();

        items nuevo = new items(
                seleccionado.getNombre(false),
                seleccionado.getNombre(true),
                cantidad,
                seleccionado.getImagen()
        );

        lista.add(nuevo);
        adapter.notifyDataSetChanged();

        edtCantidad.setText("");

        if (ingles) {
            Toast.makeText(this, "Product added",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Artículo añadido",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Crear menú contextual
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        if (ingles) {
            menu.add(Menu.NONE, 1, Menu.NONE, "Add");
            menu.add(Menu.NONE, 2, Menu.NONE, "Delete");
        } else {
            menu.add(Menu.NONE, 1, Menu.NONE, "Añadir");
            menu.add(Menu.NONE, 2, Menu.NONE, "Eliminar");
        }
    }

    // Acciones del menú contextual
    @Override
    public boolean onContextItemSelected(android.view.MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(item);
        }

        if (item.getItemId() == 1) {

            anadirProducto();
            return true;

        } else if (item.getItemId() == 2) {

            lista.remove(info.position);
            adapter.notifyDataSetChanged();

            return true;
        }

        return super.onContextItemSelected(item);
    }
}