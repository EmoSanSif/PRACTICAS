package Modelo;

import java.sql.Connection;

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


}
