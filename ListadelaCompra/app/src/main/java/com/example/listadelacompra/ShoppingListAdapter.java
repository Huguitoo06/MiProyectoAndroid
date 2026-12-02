package com.example.listadelacompra;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Activity activity;
    private ArrayList<items> lista;
    private boolean ingles = false;

    public ShoppingListAdapter(Activity activity, ArrayList<items> lista) {
        this.activity = activity;
        this.lista = lista;
    }

    public void cambiarIdioma(boolean ingles) {
        this.ingles = ingles;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(activity)
                    .inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imagen = convertView.findViewById(R.id.imgProducto);
        TextView nombre = convertView.findViewById(R.id.txtNombre);
        TextView cantidad = convertView.findViewById(R.id.txtCantidad);
        Button eliminar = convertView.findViewById(R.id.btnEliminar);

        final int posicion = position;

        items producto = lista.get(position);

        imagen.setImageResource(producto.getImagen());
        nombre.setText(producto.getNombre(ingles));

        if (ingles) {
            cantidad.setText("Quantity: " + producto.getCantidad());
            eliminar.setText("Delete");
        } else {
            cantidad.setText("Cantidad: " + producto.getCantidad());
            eliminar.setText("Eliminar");
        }

        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.remove(posicion);
                notifyDataSetChanged();
            }
        });

        return convertView;
    }
}