package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Carrera;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class CarreraModel {
    
    private final QueryRunner runner = new QueryRunner();
            
    public List<Carrera> listar(){
        String sql = "SELECT * FROM carreras";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(Carrera.class));
        }catch(SQLException e){
            System.err.println("Error al liastar carreras:" + e.getMessage());
            return null;
        }
    }
    
    public void insertar(){}
    
    public void obtenerPorId(){}
    
    public void actualizar(){}
    
    public void eliminar(){}
    
    public void buscar(){}
    
    
}
