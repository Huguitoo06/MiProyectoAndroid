package com.example.listadelacompra;

public class items {

    private String nombreES;
    private String nombreEN;
    private String cantidad;
    private int imagen;

    public items(String nombreES, String nombreEN, String cantidad, int imagen) {
        this.nombreES = nombreES;
        this.nombreEN = nombreEN;
        this.cantidad = cantidad;
        this.imagen = imagen;
    }

    public String getNombre(boolean ingles) {
        if (ingles) {
            return nombreEN;
        } else {
            return nombreES;
        }
    }

    public String getCantidad() {
        return cantidad;
    }

    public int getImagen() {
        return imagen;
    }
}