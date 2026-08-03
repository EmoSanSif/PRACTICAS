package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Paquete {
    private int id;
    private String numero_paquete;
    private int peso;
    private String nombre_destino;
    private String tipo_envio;
    private Connection con;


    /* CONSTRUCTORES */

    public Paquete() {
    }

    public Paquete(String numero_paquete, int peso, String nombre_destino, String tipo_envio) throws Exception {
        this.numero_paquete = numero_paquete;
        this.peso = peso;
        this.nombre_destino = nombre_destino;
        this.tipo_envio = tipo_envio;
        this.id = id;
        this.con = Conexion.getConexion();
    }

    /* GETTERS Y SETTERS */

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero_paquete() {
        return numero_paquete;
    }

    public void setNumero_paquete(String numero_paquete) {
        this.numero_paquete = numero_paquete;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public String getNombre_destino() {
        return nombre_destino;
    }

    public void setNombre_destino(String nombre_destino) {
        this.nombre_destino = nombre_destino;
    }

    public String getTipo_envio() {
        return tipo_envio;
    }

    public void setTipo_envio(String tipo_envio) {
        this.tipo_envio = tipo_envio;
    }

    /* METODOS */



    /* METODOS SQL */

    //1. Crear paquete

    public static int crearPaquete(String numero_paquete, int peso, String nombre_destino, String tipo_envio) throws Exception{
        String sql = "INSERT into Paquete (numero_paquete, peso, nombre_destino, tipo) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql))
        {
            pstmt.setString(1, numero_paquete);
            pstmt.setInt(2, peso);
            pstmt.setString(3, nombre_destino);
            pstmt.setString(4, tipo_envio);

            return pstmt.executeUpdate();
        }

    }

    //2. Eliminar un paquete

        public static int eliminarPaquete(String numero_paquete) throws Exception{
        String sql = "DELETE from Paquete where numero_paquete = ?";
        try (Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql);)
        {
         pstmt.setString(1, numero_paquete);

         return pstmt.executeUpdate();
        }

        }
    //3. Mostrar paquetes por tipo de envio

        public static void mostrarPaquetes(String tipo_envio)  throws Exception{
        String sql = "SELECT * FROM Paquete WHERE tipo = ?";

        try (Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql);)
            {
                pstmt.setString(1, tipo_envio);
                ResultSet rs = pstmt.executeQuery();

                System.out.println("======= LISTA DE PAQUETES " + tipo_envio + " =======");

                while (rs.next()) {
                    int id = rs.getInt("id_paquete");
                    String numero_paquete = rs.getString("numero_paquete");
                    int peso = rs.getInt("peso");
                    String nombre_destino = rs.getString("nombre_destino");

                    System.out.printf("\"ID: %-4d | Numero Paquete: %-10s | Peso: %-4d | Nombre Destino: %-15s %n"
                            , id, numero_paquete, peso, nombre_destino);

                }
                System.out.println("============================================");
            }
        }

    //4. Actualizar un paquete por numero del paquete

        public static int actualizarPaquete(String numero_paquete, int nuevo_peso, String nuevo_nombre_destino, String nuevo_tipo_envio)  throws Exception{
        String sql = "UPDATE Paquete SET peso = ?, nombre_destino = ?, tipo = ? WHERE numero_paquete = ?";

        try (Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql);)
        {
            pstmt.setInt(1, nuevo_peso);
            pstmt.setString(2, nuevo_nombre_destino);
            pstmt.setString(3, nuevo_tipo_envio);
            pstmt.setString(4, numero_paquete);

            return pstmt.executeUpdate();
        }
        }

    //5. Contar cuantos paquetes hay por tipo de envio y el total

        public static void contarPaquetes()  throws Exception{
        String sql = "SELECT tipo, COUNT(*) AS total FROM Paquete GROUP BY tipo";

        try (Connection con = Conexion.getConexion();
        PreparedStatement pstmt = con.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();)
        {
            int total_estandar = 0;
            int total_express = 0;
            int total_internacional = 0;

            System.out.println("======= CANTIDAD DE PAQUETES =======");

            while (rs.next()) {
                String tipo = rs.getString("tipo");
                int total = rs.getInt("total");

                String tipo_env = tipo.trim().toLowerCase();

                if(tipo_env.equals("estandar")){
                    total_estandar = total;
                }
                if(tipo_env.equals("express")){
                    total_express = total;
                }
                if(tipo_env.equals("internacional")){
                    total_internacional = total;
                }
                }
            System.out.println("Total de paquetes estandar: " + total_estandar);
            System.out.println("Total de paquetes express: " + total_express);
            System.out.println("Total de paquetes internacional: " + total_internacional);
            System.out.println("Total de paquetes en la paqueteria: " + (total_estandar + total_express + total_internacional));
            }
        }
}

