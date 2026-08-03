package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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

    public static int eliminarCuenta(String nombre) throws Exception {
        String sql = "DELETE FROM Cuenta WHERE nombre = ?";

        try (Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);)
        {
            pstmt.setString(1, nombre);

            return pstmt.executeUpdate();
        }
    }
    //3. Mostrar las cuentas por tipo de plan

    public static void mostrarCuentasPorPlan(String tipo) throws Exception {
        String sql  = "SELECT * FROM Cuenta WHERE tipo_plan = ?";

        try (Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);)
        {
            pstmt.setString(1,tipo);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("======= MENU DE CUENTAS CON EL PLAN " + tipo + " =======");
            while (rs.next()) {
                int id = rs.getInt("id_cuenta");
                String nombre = rs.getString("nombre");
                String usuario = rs.getString("usuario");

                System.out.printf("ID: %-4d | Nombre: %-10s | Usuario: %s%n",
                        id, nombre, usuario);
            }
            System.out.println("=====================================");
        }
    }

    //4. Cambiar de plan en una cuenta

    public static int modificarCuenta(String nombre, String n_plan) throws Exception {
        String sql = "UPDATE Cuenta SET tipo_plan = ? WHERE nombre = ?";

        try (Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);)
        {
            pstmt.setString(1, n_plan);
            pstmt.setString(2, nombre);

            return pstmt.executeUpdate();
        }
    }

    //5. Contar cuantas cuentas son de que tipo

    public static void contarCuentas() throws Exception {
        String sql = "SELECT tipo_plan ,COUNT(*) AS total FROM Cuenta GROUP BY tipo_plan";

        try(Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();)
        {
            int total_Gratis = 0;
            int total_Estandar = 0;
            int total_Premiun = 0;

            System.out.println("======= CANTIDAD DE CUENTAS =======");
            while (rs.next()) {
                String plan = rs.getString("tipo_plan");
                int total = rs.getInt("total");

                String tipo_plan = plan.trim().toLowerCase();

                if(tipo_plan.equals("gratis")){
                    total_Gratis = total;
                }
                if(tipo_plan.equals("estandar")){
                    total_Estandar = total;
                }
                if(tipo_plan.equals("premiun")){
                    total_Premiun = total;
                }
            }
            System.out.println("Cuentas Gratis: " + total_Gratis);
            System.out.println("Cuentas Estandar: " + total_Estandar);
            System.out.println("Cuentas Premiun: " + total_Premiun);
            System.out.println("Cuentas totales en el servicio: " + (total_Estandar + total_Premiun + total_Gratis));
            System.out.println("==================================");
        }
    }
}
