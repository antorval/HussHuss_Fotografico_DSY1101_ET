package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Model.SesionFotografica;
import java.util.List;

public interface ISesionDao {
    List<SesionFotografica> listarTodos() throws EstudioException;
    void insertar(SesionFotografica sesion) throws EstudioException;
    void actualizar(SesionFotografica sesion) throws EstudioException;
    void eliminar(String codigo) throws EstudioException;
    String siguienteCodigo() throws EstudioException;
}