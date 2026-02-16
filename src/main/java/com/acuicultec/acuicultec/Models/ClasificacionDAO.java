package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
//import javafx.collections.ObservableList;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.Objects;
import java.util.ArrayList;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.sql.Statement;

/**
 * DAO para Clasificacion con manejo de generated keys en insert local y
 * replicación a cloud.
 */
public class ClasificacionDAO {

    private static ClasificacionDAO instance;

    private ClasificacionDAO() {
    }

    public static ClasificacionDAO getInstance() {
        if (instance == null) {
            instance = new ClasificacionDAO();
        }
        return instance;
    }

    public ArrayList<Clasificacion> getClasificacion(int nivel) {
        ArrayList<Clasificacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM clasificacion" + nivel;
        try (ResultSet rs = ConnectionBD.Consulta(sql)) {
            while (rs.next()) {
                Clasificacion c = new Clasificacion();
                c.setIdClasificacion(rs.getInt(1));// idclasificacionN
                c.setNombre(rs.getString(2)); // nombre
                c.setActivo(rs.getInt(3) == 1); // activo
                if (rs.getMetaData().getColumnCount() == 4) {
                    c.setIdPadre(rs.getInt(4)); // idclasificacion(N-1)
                } else {
                    c.setIdPadre(0);
                }
                c.setIdTabla(nivel);
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error en getClasificacion: " + e.getMessage());
        }
        return lista;
    }

    public boolean insert(Clasificacion data) {
        if (data == null)
            return false;

        String sqlLocal;
        Object[] paramsLocal;

        if (data.getIdPadre() == 0) {
            sqlLocal = "INSERT INTO clasificacion" + data.getIdTabla() + " (nombre, activo) VALUES (?, ?)";
            paramsLocal = new Object[] { data.getNombre(), data.isActivo() ? 1 : 0 };
        } else {
            sqlLocal = "INSERT INTO clasificacion" + data.getIdTabla() +
                    " (nombre, activo, idclasificacion" + (data.getIdTabla() - 1) + ") VALUES (?, ?, ?)";
            paramsLocal = new Object[] { data.getNombre(), data.isActivo() ? 1 : 0, data.getIdPadre() };
        }

        // 1) Insert local y obtener generated key
        Connection connLocal = ConnectionBD.getConexion();
        if (connLocal == null) {
            System.out.println("No hay conexión local disponible");
            return false;
        }

        try (PreparedStatement ps = connLocal.prepareStatement(sqlLocal, Statement.RETURN_GENERATED_KEYS)) {
            // set params
            for (int i = 0; i < paramsLocal.length; i++) {
                ps.setObject(i + 1, paramsLocal[i]);
            }

            int affected = ps.executeUpdate();
            if (affected == 0) {
                connLocal.rollback();
                System.out.println("Insert local no afectó filas");
                return false;
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys != null && keys.next()) {
                    int generatedId = keys.getInt(1);
                    data.setIdClasificacion(generatedId); // asignamos el id al objeto en memoria
                } else {
                    connLocal.rollback();
                    System.out.println("No se obtuvo generated key en local");
                    return false;
                }
            }

            // commit local
            connLocal.commit();
        } catch (SQLException e) {
            try {
                if (connLocal != null)
                    connLocal.rollback();
            } catch (SQLException ex) {
                /* ignore */ }
            System.out.println("Error al insertar en local: " + e.getMessage());
            return false;
        }

        // 2) Intentar replicar en cloud (si existe). No necesitamos generated key de la
        // cloud.
        Connection connCloud = ConnectionBD.getConexionCloud();
        if (connCloud != null) {
            try {
                boolean okCloud = ConnectionBD.executeUpdate(
                        new Connection[] { connCloud },
                        sqlLocal,
                        paramsLocal,
                        true);
                if (!okCloud) {
                    System.out.println(
                            "Insert en cloud falló, pero local insertado (id=" + data.getIdClasificacion() + ")");
                }
            } catch (SQLException e) {
                System.out.println("Error al insertar en cloud: " + e.getMessage());
            }
        } else {
            System.out.println("Insert local OK (no hay cloud): id=" + data.getIdClasificacion());
        }

        return true;
    }

    public boolean update(Clasificacion data) {
        String sql = "UPDATE clasificacion" + data.getIdTabla() +
                " SET nombre = ?, activo = ? WHERE idclasificacion" + data.getIdTabla() + " = ?";
        Object[] params = { data.getNombre(), data.isActivo() ? 1 : 0, data.getIdClasificacion() };
        try {
            return ConnectionBD.executeUpdate(
                    new Connection[] { ConnectionBD.getConexion(), ConnectionBD.getConexionCloud() },
                    sql, params, true);
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(Clasificacion data) {
        String sql = "DELETE FROM clasificacion" + data.getIdTabla() +
                " WHERE idclasificacion" + data.getIdTabla() + " = ?";
        Object[] params = { data.getIdClasificacion() };
        try {
            return ConnectionBD.executeUpdate(
                    new Connection[] { ConnectionBD.getConexion(), ConnectionBD.getConexionCloud() },
                    sql, params, true);
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    // getClasificacion(nivel) lo puedes implementar con SELECT * FROM
    // clasificacionN
}