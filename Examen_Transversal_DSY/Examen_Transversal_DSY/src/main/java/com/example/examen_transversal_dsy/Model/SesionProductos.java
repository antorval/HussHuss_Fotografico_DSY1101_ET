package com.example.examen_transversal_dsy.Model;

import java.sql.Date;

public class SesionProductos extends SesionFotografica {
    private int prodFotografiados;
    private String fondosUtilizados;
    private int costo_Fondo;

    public SesionProductos(String codigo, String descripcion, Date fechaRegistro, String estado, String cliente, String lugar, int costo_base, int prodFotografiados, String fondosUtilizados) {
        super(codigo, descripcion, fechaRegistro, estado, cliente, lugar, costo_base);
        this.prodFotografiados = prodFotografiados;
        this.fondosUtilizados = fondosUtilizados;
        this.costo_Fondo = costo_Fondo;
    }

    public int getProdFotografiados() {
        return prodFotografiados;
    }

    public void setProdFotografiados(int prodFotografiados) {
        this.prodFotografiados = prodFotografiados;
    }

    public String getFondosUtilizados() {
        return fondosUtilizados;
    }

    public void setFondosUtilizados(String fondosUtilizados) {
        this.fondosUtilizados = fondosUtilizados;
    }

    public int getCosto_Fondo() {
        return costo_Fondo;
    }

    public void setCosto_Fondo(int costo_Fondo) {
        this.costo_Fondo = costo_Fondo;
    }

    @Override
    public int calcularValor() {
        int total = 20000 + (prodFotografiados * 1500);
        if ("Ambientado".equalsIgnoreCase(fondosUtilizados)) {
            total += 10000;
        }
        return total;
    }
}
