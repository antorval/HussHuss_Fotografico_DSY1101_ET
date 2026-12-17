package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Model.SesionFotografica;
import java.util.List;

public class SesionRepository {
    private final ISesionDao dao;

    public SesionRepository(ISesionDao dao) {
        this.dao = dao;
    }

    public List<SesionFotografica> obtenerTodas() throws EstudioException {
        return dao.listarTodos();
    }

    public void guardar(SesionFotografica sesion) throws EstudioException {
        dao.insertar(sesion);
    }

    public void actualizar(SesionFotografica sesion) throws EstudioException {
        dao.actualizar(sesion);
    }

    public void eliminar(String codigo) throws EstudioException {
        dao.eliminar(codigo);
    }
    public String obtenerSiguienteCodigo() throws EstudioException {
        return dao.siguienteCodigo();
    }
}