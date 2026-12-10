package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Materia;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class MateriaModel {
    
    private final QueryRunner runner = new QueryRunner();
            
    public List<Materia> listar(){
        String sql = "SELECT * FROM materias";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(Materia.class));
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return null;
        }
    }
    
    public boolean insertar(Materia materia){
        String sql = "INSERT INTO materias (nombre, carrera, claveMateria, creditos, "
                + "horas_semana, semestre) values(?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConnection()){
            int filas = runner.update(con, sql, materia.getNombre(),
                    materia.getCarrera(), materia.getClaveMateria(),
                    materia.getCreditos(),materia.getHoras_semana(), 
                    materia.getSemestre());
            return filas > 0;
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return false;
        }
    }
    
    public Materia obtenerPorId(int id){
        String sql = "SELECT * FROM materias where id=?";
        try (Connection con = ConexionDB.getConnection()) {
            return runner.query(con, sql, new BeanHandler<>(Materia.class),id);
        } catch (SQLException e) {
            System.err.println("Error al obtener materia: " + e.getMessage());
            return null;
        }
    }
    
    public boolean actualizar(Materia materia){
        String sql = "UPDATE materias SET nombre = ?, carrera_id = ?, clave_materia = ?, creditos = ?, "
                + "horas_semana = ?, semestre = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, materia.getNombre(), materia.getCarrera().getId(),
                    materia.getClaveMateria(), materia.getCreditos(),
                    materia.getHoras_semana(), materia.getSemestre(), materia.getId());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar materia: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminar(int id){
        String sql = "DELETE FROM materias where id = ?";
        try (Connection con = ConexionDB.getConnection()){
            int filas = runner.update(con, sql, id);
            return filas > 0;
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return false;
        }
    }
}
