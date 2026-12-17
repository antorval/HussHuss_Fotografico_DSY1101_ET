package com.example.examen_transversal_dsy.Model;

import java.sql.Date;

public class SesionRetrato extends SesionFotografica {
    private int participantes;
    private int cantFotosEditadas;


    public SesionRetrato(String codigo, String descripcion, Date fechaRegistro, String estado, String cliente, String lugar, int costo_Base, int participantes, int cantFotosEditadas) {
        super(codigo, descripcion, fechaRegistro, estado, cliente, lugar, costo_Base);
        this.participantes = participantes;
        this.cantFotosEditadas = cantFotosEditadas;
    }

    public int getParticipantes() {
        return participantes;
    }

    public void setParticipantes(int participantes) {
        this.participantes = participantes;
    }

    public int getCantFotosEditadas() {
        return cantFotosEditadas;
    }

    public void setCantFotosEditadas(int cantFotosEditadas) {
        this.cantFotosEditadas = cantFotosEditadas;
    }


    @Override
    public int calcularValor() {
        return 18000 + (participantes * 4000) + (cantFotosEditadas * 1000);
    }


}


