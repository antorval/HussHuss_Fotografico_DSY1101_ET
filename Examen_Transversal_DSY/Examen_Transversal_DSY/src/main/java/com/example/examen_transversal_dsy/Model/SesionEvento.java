package com.example.examen_transversal_dsy.Model;

import com.example.examen_transversal_dsy.Dao.IValorizable;

import java.sql.Date;

public class SesionEvento extends SesionFotografica  {
    private int cantFotografos;
    private String cobertura;
    private int horas;
    private int cantFotosEditadas;

    public SesionEvento(String codigo, String descripcion, Date fechaRegistro, String estado, String cliente, String lugar, int costo_base, int cantFotografos, String cobertura, int horas, int cantFotosEditadas) {
        super(codigo, descripcion, fechaRegistro, estado, cliente, lugar, costo_base);
        this.cantFotografos = cantFotografos;
        this.cobertura = cobertura;
        this.horas = horas;
        this.cantFotosEditadas = cantFotosEditadas;
    }

    public int getCantFotografos() {
        return cantFotografos;
    }

    public void setCantFotografos(int cantFotografos) {
        this.cantFotografos = cantFotografos;
    }

    public String getCobertura() {
        return cobertura;
    }

    public void setCobertura(String cobertura) {
        this.cobertura = cobertura;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public int getCantFotosEditadas() {
        return cantFotosEditadas;
    }

    public void setCantFotosEditadas(int cantFotosEditadas) {
        this.cantFotosEditadas = cantFotosEditadas;
    }

    @Override
    public int calcularValor() {
        return 25000 + (horas * 20000) + (cantFotosEditadas * 500);
    }
}