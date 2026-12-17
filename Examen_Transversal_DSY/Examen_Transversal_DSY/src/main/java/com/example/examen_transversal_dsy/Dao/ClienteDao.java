package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Database.DatabaseConnection;
import com.example.examen_transversal_dsy.Model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDao implements IClienteDao {

    @Override
    public List<Cliente> listarTodos() throws EstudioException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY codigo_cliente";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new EstudioException("Error al listar los clientes desde la base de datos", e);
        }
        return lista;
    }

    @Override
    public Cliente buscarPorCodigo(String codigo) throws EstudioException {
        String sql = "SELECT * FROM cliente WHERE codigo_cliente = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return (rs.next()) ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new EstudioException("Error al buscar el cliente.", e);
        }
    }

    @Override
    public String siguienteCodigo() throws EstudioException {
        String sql = "SELECT MAX(CAST(SUBSTRING(codigo_cliente, 4) AS UNSIGNED)) FROM cliente";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int ultimo = rs.next() ? rs.getInt(1) : 0;
            return String.format("CL-%04d", ultimo + 1);
        } catch (SQLException e) {
            throw new EstudioException("Error al generar el código del cliente.", e);
        }
    }

    @Override
    public void insertar(Cliente c) throws EstudioException {
        String sql = "INSERT INTO cliente(codigo_cliente, nombre, rut, telefono, correo) VALUES (?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCodigoCliente());
            ps.setString(2, c.getNombreCliente());
            ps.setString(3, c.getRutCliente());
            ps.setInt(4, c.getTelefonoCliente());
            ps.setString(5, c.getCorreoCliente());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new EstudioException("Error al guardar el cliente.", e);
        }
    }

    @Override
    public void actualizar(Cliente c) throws EstudioException {
        String sql = "UPDATE cliente SET nombre=?, rut=?, telefono=?, correo=? WHERE codigo_cliente=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombreCliente());
            ps.setString(2, c.getRutCliente());
            ps.setInt(3, c.getTelefonoCliente());
            ps.setString(4, c.getCorreoCliente());
            ps.setString(5, c.getCodigoCliente());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new EstudioException("Error al actualizar el cliente.", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws EstudioException {
        String sql = "DELETE FROM cliente WHERE codigo_cliente=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new EstudioException("Error al eliminar el cliente.", e);
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getString("codigo_cliente"),
                rs.getString("nombre"),
                Integer.parseInt(rs.getString("rut")),
                rs.getInt("telefono"),
                rs.getString("correo"));
    }
}