package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Cuenta {
    private int id;
    private String nombre;
    private String usuario;
    private String plan;
    private Connection con;

    /* CONSTRUCTORES */

    public Cuenta() {
    }

    public Cuenta(String nombre, String usuario, String plan) throws Exception {
        this.nombre = nombre;
        this.usuario = usuario;
        this.plan = plan;
        this.id = id;
        this.con = Conexion.getConexion();
    }

    /* GETTERS Y SETTERS */

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }

    /* METODOS */

    /* METODOS SQL */

    //1. Agregar una cuenta

    public static int agregarCuenta(String nombre, String usuario, String plan) throws Exception {
        String sql =  "INSERT INTO cuenta(nombre, usuario, tipo_plan) VALUES (?,?,?)";

        try (Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);)
        {
            pstmt.setString(1, nombre);
            pstmt.setString(2, usuario);
            pstmt.setString(3, plan);

            return pstmt.executeUpdate();
        }
    }

    //2. Eliminar una cuenta

    //3. Mostrar las cuentas por tipo de plan

    //4. Cambiar de plan en una cuenta

    //5. Contar cuantas cuentas son de que tipo
}
