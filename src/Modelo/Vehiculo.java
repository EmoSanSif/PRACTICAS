package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Vehiculo {
    private int id;
    private int horas;
    private String placa;
    private String marca;
    private String modelo;
    private String tipo;
    private Connection con;

    /* CONSTRUCTORES */

    public Vehiculo() {
    }

    public Vehiculo(int horas, String placa, String marca, String modelo, String tipo) throws Exception {
        this.horas = horas;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.id = id;
        this.con = Conexion.getConexion();
    }

    /* GETTERS Y SETTERS */

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }

    /* METODOS */

    /* METODOS SQL */

    //1. Insertar vehiculos al estacionamiento

    public static int agregarVehiculo(int horas, String placa, String marca, String modelo, String tipo) throws Exception {
        String sql = "INSERT INTO Vehciulo (horas, placa, marca, modelo, tipo) VALUES (?, ?, ?, ?, ?)";

        try(Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql))
        {
            pstmt.setInt(1, horas);
            pstmt.setString(2, placa);
            pstmt.setString(3, marca);
            pstmt.setString(4, modelo);
            pstmt.setString(5, tipo);

            return pstmt.executeUpdate();
        }
    }
    //2. Eliminar vehiculos por la placa

    public static int eliminarVehiculo(String placa) throws Exception {
        String sql = "DELETE FROM Vehciulo WHERE placa = ?";

        try(Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql))
        {
           pstmt.setString(1, placa);

           return pstmt.executeUpdate();
        }
    }

    //3. Mostrar los vehiculos en el estacionamiento

    public static void mostrarVehiculos() throws Exception {
        String sql = "SELECT * FROM Vehciulo";

        try(Connection conexion = Conexion.getConexion();
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();)
        {
            System.out.println("======= VEHICULOS EN EL ESTACIONAMIENTO =======");
            while(rs.next())
            {
                int id = rs.getInt("id_vehiculo");
                int horas = rs.getInt("horas");
                String placa = rs.getString("placa");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String tipo = rs.getString("tipo");

                System.out.printf("ID: %-4d | Horas: %-4d | Placa: %-10s | Marca: %-15s | Modelo: %-15s | Tipoo: %s%n",
                        id, horas, placa, marca, modelo, tipo);
            }
            System.out.println("=============================================");
        }
    }

    //4. Actualizar vehiculos por la placa

    //5. Buscar los vehiculos con mas horas por tipo
}
