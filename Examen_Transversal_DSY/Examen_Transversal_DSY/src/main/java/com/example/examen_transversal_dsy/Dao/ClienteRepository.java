package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Model.Cliente;
import java.util.List;

public class ClienteRepository {
    private final IClienteDao dao;

    public ClienteRepository(IClienteDao dao) {
        this.dao = dao;
    }

    public List<Cliente> obtenerTodos() throws EstudioException {
        return dao.listarTodos();
    }

    public Cliente buscarPorCodigo(String codigo) throws EstudioException {
        return dao.buscarPorCodigo(codigo);
    }

    public String obtenerSiguienteCodigo() throws EstudioException {
        return dao.siguienteCodigo();
    }

    public void guardar(Cliente cliente) throws EstudioException {
        dao.insertar(cliente);
    }

    public void actualizar(Cliente cliente) throws EstudioException {
        dao.actualizar(cliente);
    }

    public void eliminar(String codigo) throws EstudioException {
        dao.eliminar(codigo);
    }
}