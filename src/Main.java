import Modelo.Conexion;

import java.sql.Connection;

void main() {

    try{
       Connection con = Conexion.getConexion();
       System.out.println("Conectado con exito");
    }
    catch (Exception e) {
        System.out.println("Error al conectar con la base de datos " + e.getMessage());
    }
}