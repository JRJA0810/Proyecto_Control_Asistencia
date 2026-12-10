package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Clase;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import mx.pitallacontroldeasistencia.entities.Materia;

public class ClaseModel {
    
    private final QueryRunner runner = new QueryRunner();

    public List<Clase> listar() {
        String sql = "SELECT c.id, c.horario, c.numero_aula, c.dias_semana, c.costo, "
                + "c.ciclo_escolar, c.modalidad, m.id AS mat_id, m.nombre AS mat_nombre "
                + "FROM clases c LEFT JOIN materias m ON c.materia_id = m.id";
        List<Clase> lista = new ArrayList<>();
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Clase c = new Clase();
                c.setId(rs.getInt("id"));
                c.setHorario(rs.getString("horario"));
                c.setNumeroAula(rs.getString("numero_aula"));
                c.setDiasSemana(rs.getString("dias_semana"));
                c.setCosto(rs.getDouble("costo"));
                c.setCicloEscolar(rs.getString("ciclo_escolar"));
                c.setModalidad(rs.getString("modalidad"));

                Materia mat = new Materia();
                mat.setId(rs.getInt("mat_id"));
                mat.setNombre(rs.getString("mat_nombre"));
                c.setMateria(mat);

                lista.add(c);
            }
            return lista;
        } catch (SQLException e) {
            System.err.println("Error al listar clases: " + e.getMessage());
            return null;
        }
    }

    public List<Clase> listarPorAlumno(int alumnoId) {
        String sql = "SELECT c.id, c.horario, c.numero_aula, c.dias_semana, c.costo, "
                + "c.ciclo_escolar, c.modalidad, m.id AS mat_id, m.nombre AS mat_nombre "
                + "FROM alumnos_clases ac "
                + "INNER JOIN clases c ON ac.clase_id = c.id "
                + "LEFT JOIN materias m ON c.materia_id = m.id "
                + "WHERE ac.alumno_id = ? AND ac.estado = 'activo'";
        List<Clase> lista = new ArrayList<>();
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, alumnoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Clase c = new Clase();
                    c.setId(rs.getInt("id"));
                    c.setHorario(rs.getString("horario"));
                    c.setNumeroAula(rs.getString("numero_aula"));
                    c.setDiasSemana(rs.getString("dias_semana"));
                    c.setCosto(rs.getDouble("costo"));
                    c.setCicloEscolar(rs.getString("ciclo_escolar"));
                    c.setModalidad(rs.getString("modalidad"));

                    Materia mat = new Materia();
                    mat.setId(rs.getInt("mat_id"));
                    mat.setNombre(rs.getString("mat_nombre"));
                    c.setMateria(mat);

                    lista.add(c);
                }
            }
            return lista;
        } catch (SQLException e) {
            System.err.println("Error al listar clases por alumno: " + e.getMessage());
            return lista;
        }
    }

    public boolean insertar(Clase clase) {
        String sql = "INSERT INTO clases (materia_id, maestro_id, hora_inicio, hora_fin, numero_aula, "
                + "dias_semana, costo, ciclo_escolar, modalidad) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    clase.getMateria().getId(), clase.getMaestro().getId(),
                    clase.getHorario(), clase.getNumeroAula(),
                    clase.getDiasSemana(), clase.getCosto(), clase.getCicloEscolar(),
                    clase.getModalidad());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar clase: " + e.getMessage());
            return false;
        }
    }

    public Clase obtenerPorId(int id) {
        String sql = "SELECT * FROM clases where id=?";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con,sql, new BeanHandler<>(Clase.class),id);
        }catch(SQLException e){
            System.err.println("Error al obtener clase: " + e.getMessage());
            return null;
        }
    }

    public boolean actualizar(Clase clase) {
        String sql = "UPDATE clases SET materia_id = ?, maestro_id = ?, hora_inicio = ?, hora_fin = ?, "
                + "numero_aula = ?, dias_semana = ?, costo = ?, ciclo_escolar = ?, modalidad = ? "
                + "WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    clase.getMateria().getId(), clase.getMaestro().getId(),
                    clase.getHorario(), clase.getNumeroAula(),
                    clase.getDiasSemana(), clase.getCosto(), clase.getCicloEscolar(),
                    clase.getModalidad(), clase.getId());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar clase: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM clases WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, id);
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar clase: " + e.getMessage());
            return false;
        }
    }

    private static String vacioANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    
}
