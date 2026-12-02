package com.example.listadelacompra;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class SpinnerAdapter extends BaseAdapter {

    private Activity activity;
    private ArrayList<items> lista;
    private boolean ingles = false;

    public SpinnerAdapter(Activity activity, ArrayList<items> lista) {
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
        return crearVista(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    private View crearVista(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(activity)
                    .inflate(R.layout.spinner_item, parent, false);
        }

        ImageView imagen = convertView.findViewById(R.id.imgSpinner);
        TextView nombre = convertView.findViewById(R.id.txtSpinner);

        items producto = lista.get(position);

        imagen.setImageResource(producto.getImagen());
        nombre.setText(producto.getNombre(ingles));

        return convertView;
    }
}