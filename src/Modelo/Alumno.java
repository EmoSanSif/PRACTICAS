package Modelo;

import java.sql.Connection;

public class Alumno {
    private int id;
    private String matricula;
    private String nombre;
    private String apellidos;
    private int edad;
    private char sexo;
    private String correo;
    private Connection con;

    /* CONSTRUCTORES */

    public Alumno() {
    }

    public Alumno(String matricula, String nombre, String apellidos, int edad, char sexo, String correo) throws Exception {
        this.id = id;
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.sexo = sexo;
        this.correo = correo;
        this.con = Conexion.getConexion();
    }

    /* SETTERS Y GETTERS */

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /* METODOS */

    //1. Crear Alumno

}
