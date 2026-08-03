import Modelo.Conexion;

import java.sql.Connection;

void main() {

    try{
        Connection con = Conexion.getConexion();
        System.out.println("Conectado");
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
}