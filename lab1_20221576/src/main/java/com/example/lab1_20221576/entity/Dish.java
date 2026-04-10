package com.example.lab1_20221576.entity;

public class Dish {
    private String nombre;
    private int precio;
    private int tiempo;


    public Dish() {
    }

    public Dish(String nombre, int precio, int tiempo) {
        this.nombre = nombre;
        this.precio = precio;
        this.tiempo = tiempo;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() { return  precio;}

    public void setPrecio(int precio) { this.precio = precio;}

    public int getTiempo() { return  tiempo;}

    public void setTiempo(int tiempo) { this.tiempo = tiempo;}
}