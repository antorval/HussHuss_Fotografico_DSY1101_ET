package com.example.examen_transversal_dsy.Dao;


public class EstudioException extends Exception {

    private static final long serialVersionUID = 1L;

    public EstudioException(String mensaje) {
        super(mensaje);
    }

    public EstudioException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
