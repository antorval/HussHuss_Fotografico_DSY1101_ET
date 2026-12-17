package com.example.examen_transversal_dsy.Dao;

import com.example.examen_transversal_dsy.Database.DatabaseConnection;
import com.example.examen_transversal_dsy.Model.SesionEvento;
import com.example.examen_transversal_dsy.Model.SesionFotografica;
import com.example.examen_transversal_dsy.Model.SesionProductos;
import com.example.examen_transversal_dsy.Model.SesionRetrato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SesionesDao implements ISesionDao {

    @Override
    public List<SesionFotografica> listarTodos() throws EstudioException {
        List<SesionFotografica> listaSesiones = new ArrayList<>();
        String sql = "SELECT * FROM sesion_fotografica ORDER BY codigo";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("id_tipo");
                if (tipo == 1)
                    listaSesiones.add(new SesionEvento(rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha_registro"),
                            rs.getString("estado"),
                            rs.getString("cliente"),
                            rs.getString("lugar"),
                            rs.getInt("costo_base"),
                            rs.getInt("cant_fotografos"),
                            rs.getString("cobertura"),
                            rs.getInt("horas"),
                            rs.getInt("cant_fotos_editadas")));
                else if (tipo == 2)
                    listaSesiones.add(new SesionProductos(rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha_registro"),
                            rs.getString("estado"),
                            rs.getString("cliente"),
                            rs.getString("lugar"),
                            rs.getInt("costo_base"),
                            rs.getInt("prod_fotografiados"),
                            rs.getString("fondos_utilizados")));
                else if (tipo == 3)
                    listaSesiones.add(new SesionRetrato(rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha_registro"),
                            rs.getString("estado"),
                            rs.getString("cliente"),
                            rs.getString("lugar"),
                            rs.getInt("costo_base"),
                            rs.getInt("participantes"),
                            rs.getInt("cant_fotos_editadas")));
            }
        } catch (SQLException e) {
            throw new EstudioException("Error al listar las sesiones desde la base de datos", e);
        }
        return listaSesiones;
    }

    @Override
    public void insertar(SesionFotografica sesion) throws EstudioException {
        try (Connection con = DatabaseConnection.getConnection()) {
            if (sesion instanceof SesionEvento) {
                SesionEvento ev = (SesionEvento) sesion;
                String sql = "INSERT INTO sesion_fotografica(codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base, cant_fotografos, cobertura, horas, cant_fotos_editadas, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, ev.getCodigo());
                ps.setString(2, ev.getDescripcion());
                ps.setDate(3, ev.getFechaRegistro());
                ps.setString(4, ev.getEstado());
                ps.setString(5, ev.getCliente());
                ps.setString(6, ev.getLugar());
                ps.setInt(7, ev.getcosto_Base());
                ps.setInt(8, ev.getCantFotografos());
                ps.setString(9, ev.getCobertura());
                ps.setInt(10, ev.getHoras());
                ps.setInt(11, ev.getCantFotosEditadas());
                ps.setInt(12, 1);
                ps.executeUpdate();
            } else if (sesion instanceof SesionProductos) {
                SesionProductos pr = (SesionProductos) sesion;
                String sql = "INSERT INTO sesion_fotografica(codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base, prod_fotografiados, fondos_utilizados, costo_fondo, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, pr.getCodigo());
                ps.setString(2, pr.getDescripcion());
                ps.setDate(3, pr.getFechaRegistro());
                ps.setString(4, pr.getEstado());
                ps.setString(5, pr.getCliente());
                ps.setString(6, pr.getLugar());
                ps.setInt(7, pr.getcosto_Base());
                ps.setInt(8, pr.getProdFotografiados());
                ps.setString(9, pr.getFondosUtilizados());
                ps.setInt(10, pr.getCosto_Fondo());
                ps.setInt(11, 2);
                ps.executeUpdate();
            } else if (sesion instanceof SesionRetrato) {
                SesionRetrato re = (SesionRetrato) sesion;
                String sql = "INSERT INTO sesion_fotografica(codigo, descripcion, fecha_registro, estado, cliente, lugar, costo_base, participantes, cant_fotos_editadas, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, re.getCodigo());
                ps.setString(2, re.getDescripcion());
                ps.setDate(3, re.getFechaRegistro());
                ps.setString(4, re.getEstado());
                ps.setString(5, re.getCliente());
                ps.setString(6, re.getLugar());
                ps.setInt(7, re.getcosto_Base());
                ps.setInt(8, re.getParticipantes());
                ps.setInt(9, re.getCantFotosEditadas());
                ps.setInt(10, 3);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new EstudioException("Error al guardar la sesión.", e);
        }
    }

    @Override
    public void actualizar(SesionFotografica sesion) throws EstudioException {
        try (Connection con = DatabaseConnection.getConnection()) {
            if (sesion instanceof SesionEvento) {
                SesionEvento ev = (SesionEvento) sesion;
                String sql = "UPDATE sesion_fotografica SET descripcion=?, fecha_registro=?, estado=?, cliente=?, lugar=?, costo_base=?, cant_fotografos=?, cobertura=?, horas=?, cant_fotos_editadas=?, id_tipo=1 WHERE codigo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, ev.getDescripcion());
                ps.setDate(2, ev.getFechaRegistro());
                ps.setString(3, ev.getEstado());
                ps.setString(4, ev.getCliente());
                ps.setString(5, ev.getLugar());
                ps.setInt(6, ev.getcosto_Base());
                ps.setInt(7, ev.getCantFotografos());
                ps.setString(8, ev.getCobertura());
                ps.setInt(9, ev.getHoras());
                ps.setInt(10, ev.getCantFotosEditadas());
                ps.setString(11, ev.getCodigo());
                ps.executeUpdate();
            } else if (sesion instanceof SesionProductos) {
                SesionProductos pr = (SesionProductos) sesion;
                String sql = "UPDATE sesion_fotografica SET descripcion=?, fecha_registro=?, estado=?, cliente=?, lugar=?, costo_base=?, prod_fotografiados=?, fondos_utilizados=?, costo_fondo=?, id_tipo=2 WHERE codigo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, pr.getDescripcion());
                ps.setDate(2, pr.getFechaRegistro());
                ps.setString(3, pr.getEstado());
                ps.setString(4, pr.getCliente());
                ps.setString(5, pr.getLugar());
                ps.setInt(6, pr.getcosto_Base());
                ps.setInt(7, pr.getProdFotografiados());
                ps.setString(8, pr.getFondosUtilizados());
                ps.setInt(9, pr.getCosto_Fondo());
                ps.setString(10, pr.getCodigo());
                ps.executeUpdate();
            } else if (sesion instanceof SesionRetrato) {
                SesionRetrato re = (SesionRetrato) sesion;
                String sql = "UPDATE sesion_fotografica SET descripcion=?, fecha_registro=?, estado=?, cliente=?, lugar=?, costo_base=?, participantes=?, cant_fotos_editadas=?, id_tipo=3 WHERE codigo=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, re.getDescripcion());
                ps.setDate(2, re.getFechaRegistro());
                ps.setString(3, re.getEstado());
                ps.setString(4, re.getCliente());
                ps.setString(5, re.getLugar());
                ps.setInt(6, re.getcosto_Base());
                ps.setInt(7, re.getParticipantes());
                ps.setInt(8, re.getCantFotosEditadas());
                ps.setString(9, re.getCodigo());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new EstudioException("Error al actualizar la sesión.", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws EstudioException {
        String sql = "DELETE FROM sesion_fotografica WHERE codigo=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new EstudioException("Error al eliminar la sesión.", e);
        }
    }

    @Override
    public String siguienteCodigo() throws EstudioException {
        String sql = "SELECT MAX(CAST(SUBSTRING(codigo, 5) AS UNSIGNED)) FROM sesion_fotografica";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int ultimo = rs.next() ? rs.getInt(1) : 0;
            return String.format("SES-%03d", ultimo + 1);
        } catch (SQLException e) {
            throw new EstudioException("Error al generar el código de la sesión.", e);
        }
    }
}