package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.conexion.ConexionBD;
import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ExcursionDAOImpl implements ExcursionDAO {

    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        throw new PersistenciaException("Operación no implementada");
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {
        throw new PersistenciaException("Operación no implementada");
    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {
        String sql = "UPDATE excursiones.excursion SET "
                + "id_tipo = ?, codigo = ?, participantes = ?, "
                + "distancia_km = ?, desnivel_metros = ?, "
                + "guia_bilingue = ?, seguro_incluido = ?, "
                + "duracion_horas = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(2, excursion.getCodigo());
            ps.setInt(3, excursion.getParticipantes());
            ps.setDouble(4, excursion.getDistanciaKm());

            if (excursion instanceof Trekking trekking) {

                ps.setInt(1, 1);
                ps.setDouble(5, trekking.getDesnivelMetros());
                ps.setBoolean(6, trekking.isGuiaBilingue());
                ps.setBoolean(7, trekking.isSeguroIncluido());
                ps.setNull(8, java.sql.Types.DECIMAL);

            } else if (excursion instanceof Kayak kayak) {

                ps.setInt(1, 2);
                ps.setNull(5, java.sql.Types.DECIMAL);
                ps.setNull(6, java.sql.Types.BOOLEAN);
                ps.setNull(7, java.sql.Types.BOOLEAN);
                ps.setDouble(8, kayak.getDuracionHoras());

            }

            ps.setInt(9, excursion.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar la excursión");
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        String sql = "DELETE FROM excursiones.excursion WHERE id = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar la excursión");
        }
    }
}