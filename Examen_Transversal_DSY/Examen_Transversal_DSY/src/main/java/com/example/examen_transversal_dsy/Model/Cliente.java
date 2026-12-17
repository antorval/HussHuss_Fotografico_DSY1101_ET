package com.example.examen_transversal_dsy.Model;

public class Cliente {
    private String codigoCliente;
    private String nombreCliente;
    private String rutCliente;
    private int telefonoCliente;
    private String correoCliente;

    public Cliente(String codigoCliente, String nombreCliente, int rutCliente, int telefonoCliente, String correoCliente) {
        this.codigoCliente = codigoCliente;
        this.nombreCliente = nombreCliente;
        this.rutCliente = String.valueOf(rutCliente);
        this.telefonoCliente = telefonoCliente;
        this.correoCliente = correoCliente;
    }

    public Cliente(String codigoCliente, String nombreCliente, String rutCliente, int telefonoCliente, String correoCliente) {
        this.codigoCliente = codigoCliente;
        this.nombreCliente = nombreCliente;
        this.rutCliente = rutCliente;
        this.telefonoCliente = telefonoCliente;
        this.correoCliente = correoCliente;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public int getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(int telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }
}