package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Model.Cliente;
import java.util.List;

public interface IClienteDao {
    List<Cliente> listarTodos() throws EstudioException;

    Cliente buscarPorCodigo(String codigo) throws EstudioException;

    String siguienteCodigo() throws EstudioException;

    void insertar(Cliente cliente) throws EstudioException;

    void actualizar(Cliente cliente) throws EstudioException;

    void eliminar(String codigo) throws EstudioException;
}