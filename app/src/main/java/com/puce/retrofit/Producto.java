package com.puce.retrofit;

import com.google.gson.annotations.SerializedName;

public class Producto {
    @SerializedName("record")
    String record;
    String nombre;
    String descripcion;
    Double precio;
    String usuario;

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdUsuario(String idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descipcion) {
        this.descripcion = descipcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
