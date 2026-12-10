package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Clase;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class ClaseModel {
    
    private final QueryRunner runner = new QueryRunner();

    public List<Clase> listar() {
        String sql = "SELECT * FROM clases";
       try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(Clase.class));
        }catch(SQLException e){
            System.err.println("Error al listar clases:" + e.getMessage());
            return null;
        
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

    public Collection<? extends Clase> listarPorAlumno(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
