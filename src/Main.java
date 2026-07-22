import Modelo.Conexion;
import java.sql.Connection;

void main() {

    try(Connection con = Conexion.getConexion()){
        System.out.println("Conectado exitosamente");
    }
    catch (Exception e) {
        System.out.println("conexion fallida " + e.getMessage());
    }
}