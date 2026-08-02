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

                System.out.printf("ID: %-4d | Horas: %-4d | Placa: %-10s | Marca: %-15s | Modelo: %-15s | Tipo: %s%n",
                        id, horas, placa, marca, modelo, tipo);
            }
            System.out.println("=============================================");
        }
    }

    //4. Actualizar vehiculos por la placa

    public static int actualizarVehiculo(int n_horas, String placa, String n_marca, String n_modelo, String n_tipo) throws Exception {
        String sql = "UPDATE Vehciulo SET horas = ?, marca = ?, modelo = ?, tipo = ? WHERE placa = ?";

        try(Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);)
        {
         pstmt.setInt(1, n_horas);
         pstmt.setString(2, n_marca);
         pstmt.setString(3, n_modelo);
         pstmt.setString(4, n_tipo);
         pstmt.setString(5, placa);

         return pstmt.executeUpdate();
        }
    }

    //5. Buscar los vehiculos con mas horas por tipo

    // METODO HECHO POR MI
    // Para intentar lograr buscar los vehiculos con mas horas de cada tipo pero no sirve y nose porque
    /*
    public static void BuscarMayorHoras() throws Exception {
        String sql = "SELECT * FROM Vehciulo";

        try(Connection conexion = Conexion.getConexion();
        PreparedStatement pstmt = conexion.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();)
        {
            int horas_carro = 0;
            int horas_moto = 0;
            int horas_camion = 0;

            int hora_carro = 0;
            int hora_moto = 0;
            int hora_camion = 0;
            String placa_carro = "";
            String placa_moto = "";
            String placa_camion = "";
            String marca_carro = "";
            String marca_moto = "";
            String marca_camion = "";
            String modelo_carro = "";
            String modelo_moto = "";
            String modelo_camion = "";

            while (rs.next()) {
                String tipo = rs.getString("tipo");
                int horas = rs.getInt("horas");

                if (tipo.equals("carro")) {
                    if (horas_carro < horas) {
                        hora_carro = rs.getInt("horas");
                        placa_carro = rs.getString("placa");
                        marca_carro = rs.getString("marca");
                        modelo_carro = rs.getString("modelo");
                    }
                }
                if (tipo.equals("moto")) {
                    if (horas_moto < horas) {
                        hora_moto = rs.getInt("horas");
                        placa_moto = rs.getString("placa");
                        marca_moto = rs.getString("marca");
                        modelo_moto = rs.getString("modelo");
                    }
                }
                if (tipo.equals("camion")) {
                    if (horas_camion < horas) {
                        hora_camion = rs.getInt("horas");
                        placa_camion = rs.getString("placa");
                        marca_camion = rs.getString("marca");
                        modelo_camion = rs.getString("modelo");
                    }
                }
            }
            System.out.println("======= LOS VEHICULOS CON MAS HORAS =======");
            System.out.println("El carro: " + placa_carro + " | HORAS: " + hora_carro + " | MARCA: " + marca_carro + " | MODELO: " + modelo_carro);
            System.out.println("La moto: " + placa_moto + " | HORAS: " + hora_moto + " | MARCA: " + marca_moto + " | MODELO: " + modelo_moto);
            System.out.println("El camion: " + placa_camion + " | HORAS: " + hora_camion + " | MARCA: " + marca_camion + " | MODELO: " + modelo_camion);
            System.out.println("===========================================");
        }
    }
    */

    // el metodo que me dio la IA de como hacerlo

    public static void mostrarVehiculoMayorHoras(String tipoVehiculo) throws Exception {
        // Usamos el signo de interrogación para el parámetro
        String sql = "SELECT TOP 1 id_vehiculo, placa, horas, tipo FROM Vehciulo WHERE tipo = ? ORDER BY horas DESC";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            // Le pasamos el tipo de vehículo (carro, moto o camion)
            pstmt.setString(1, tipoVehiculo);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.printf(" %s CON MÁS HORAS -> Placa: %-10s | Horas: %d hrs (ID: %d)%n",
                            tipoVehiculo.toUpperCase(), rs.getString("placa"), rs.getInt("horas"), rs.getInt("id_vehiculo"));
                } else {
                    System.out.println(" No hay vehículos registrados del tipo: " + tipoVehiculo);
                }
            }
        }
    }


}
