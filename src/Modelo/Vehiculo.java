package Modelo;

import java.sql.Connection;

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

    //2. Eliminar vehiculos por la placa

    //3. Mostrar los vehiculos en el estacionamiento

    //4. Actualizar vehiculos por la placa

    //5. Buscar los vehiculos con mas horas por tipo
}
