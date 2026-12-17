package com.example.examen_transversal_dsy.Model;

import com.example.examen_transversal_dsy.Dao.IValorizable;

import java.sql.Date;

public abstract class SesionFotografica implements IValorizable {
    private String Codigo;
    private String descripcion;
    private Date fechaRegistro;
    private String estado;
    private String cliente;
    private String lugar;
    private int costo_Base;

    public SesionFotografica() {
    }

    public SesionFotografica(String codigo, String descripcion, Date fechaRegistro, String estado, String cliente, String lugar, int costo_Base) {
        Codigo = codigo;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
        this.cliente = cliente;
        this.lugar = lugar;
        this.costo_Base = costo_Base;
    }

    public String getCodigo() {
        return Codigo;
    }

    public void setCodigo(String codigo) {
        Codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public int getcosto_Base() {
        return costo_Base;
    }

    public void setcosto_Base(int costo_Base) {
        this.costo_Base = costo_Base;
    }


}
