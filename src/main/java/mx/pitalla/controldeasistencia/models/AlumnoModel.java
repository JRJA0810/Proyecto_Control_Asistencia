package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Alumno;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class AlumnoModel {
    
    private final QueryRunner runner = new QueryRunner();

    public List<Alumno> listar() {
        String sql = "SELECT * FROM alumnos";
       try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(Alumno.class));
        }catch(SQLException e){
            System.err.println("Error al listar alumnos:" + e.getMessage());
            return null;
        
       }
    }

    public boolean insertar(Alumno alumno) {
        String sql = "INSERT INTO alumnos (carrera_id, itson_id, nombre, fecha_nacimiento, telefono, "
                + "correo, semestre, adeudo, becado, password) VALUES (?,?,?,?,?,?,?,?,?,SHA2(?,256))";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    alumno.getCarrera().getId(), alumno.getItson_id(), alumno.getNombre(),
                    vacioANull(alumno.getFecha_nacimiento()), alumno.getTelefono(), alumno.getCorreo(),
                    alumno.getSemestre(), alumno.getAdeudo(), alumno.isBecado(), alumno.getPassword());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar alumno: " + e.getMessage());
            return false;
        }
    }

    public Alumno obtenerPorId(int id) {
        String sql = "SELECT * FROM alumnos where id=?";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con,sql, new BeanHandler<>(Alumno.class),id);
        }catch(SQLException e){
            System.err.println("Error al obtener alumno: " + e.getMessage());
            return null;
        }
    }

    public boolean actualizar(Alumno alumno) {
        String sql = "UPDATE alumnos SET carrera_id = ?, itson_id = ?, nombre = ?, fecha_nacimiento = ?, "
                + "telefono = ?, correo = ?, semestre = ?, adeudo = ?, becado = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    alumno.getCarrera().getId(), alumno.getItson_id(), alumno.getNombre(),
                    vacioANull(alumno.getFecha_nacimiento()), alumno.getTelefono(), alumno.getCorreo(),
                    alumno.getSemestre(), alumno.getAdeudo(), alumno.isBecado(), alumno.getId());
            if (alumno.getPassword() != null && !alumno.getPassword().isEmpty()) {
                runner.update(con, "UPDATE alumnos SET password = SHA2(?,256) WHERE id = ?",
                        alumno.getPassword(), alumno.getId());
            }
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar alumno: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM alumnos WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, id);
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar alumno: " + e.getMessage());
            return false;
        }
    }

    private static String vacioANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
