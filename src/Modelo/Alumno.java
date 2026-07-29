package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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



    /* METODOS SQL */

    //1. Crear Alumno

    public static int saveAlumno(String matricula, String nombre, String apellidos, int edad, char sexo, String correo) throws Exception {
        try(Connection con = Conexion.getConexion();
            PreparedStatement pstmt = con.prepareStatement("insert into Alumno(matricula, nombre, apellidos, edad, sexo, correo) values(?, ?, ?, ?, ?, ?)");)
        {
            pstmt.setString(1, matricula);
            pstmt.setString(2, nombre);
            pstmt.setString(3, apellidos);
            pstmt.setInt(4, edad);
            pstmt.setString(5, String.valueOf(sexo)); // Convertimos el char a String con el .ValueOf
            pstmt.setString(6, correo);

            return pstmt.executeUpdate();
        }
    }

    /*
    Este funciona igual que el anterior pero envez de recibir todos lo datos como parametros
    Recibe directame el alumno con todos los datos guardados

       public static int crearAlumno(Alumno alumno) throws Exception {

    String sql = "INSERT INTO Alumno (matricula, nombre, apellidos, edad, sexo, correo) VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection con = Conexion.getConexion();
         PreparedStatement pstmt = con.prepareStatement(sql))
        {
            pstmt.setString(1, alumno.getMatricula());
            pstmt.setString(2, alumno.getNombre());
            pstmt.setString(3, alumno.getApellidos());
            pstmt.setInt(4, alumno.getEdad());
            pstmt.setString(5, String.valueOf(alumno.getSexo()));
            pstmt.setString(6, alumno.getCorreo());

            return pstmt.executeUpdate();
        }
    }

    En la clase donde tienes tu menú, pedirías los datos con el Scanner,
    crearías un objeto Alumno con esos datos, y luego simplemente llamarías a:
    int resultado = Alumno.crearAlumno(miNuevoAlumno);
     */

    //2. Mostrar los alumnos de la base de datos

    public static void mostrarAlumnos() throws Exception {
        String sql = "SELECT id_alumno, matricula, nombre, apellidos, edad, sexo, correo FROM Alumno";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery())
        {
            System.out.println("================ LISTA DE ALUMNOS ================");

            while (rs.next()) {
                int id = rs.getInt("id_alumno");
                String matricula = rs.getString("matricula");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                int edad = rs.getInt("edad");
                String sexo = rs.getString("sexo"); // Lo leemos como String
                String correo = rs.getString("correo");

                //%-4d	Imprime un número entero (d) ocupando 4 espacios, alineado a la izquierda.
                //%-10s	Imprime un texto (s) ocupando 10 espacios, alineado a la izquierda.

                System.out.printf("ID: %-4d | Matrícula: %-10s | Nombre: %-15s | Apellido: %-15s | Edad: %-3d | Sexo: %-2s | Correo: %s%n",
                        id, matricula, nombre, apellidos, edad, sexo, correo);
            }
            System.out.println("==================================================");
        }
    }

    /*
    Esta forma extrae directamente a los alumnos y los mete a un array en dicho array nosotros le indicamos como imprimirse
    Esto se hace por si queremos hacer la impresion en un metodo aparte

     public static List<Alumno> obtenerTodosLosAlumnos() throws Exception {
    List<Alumno> lista = new ArrayList<>();
    while (rs.next()) {
        Alumno a = new Alumno();
        a.setId(rs.getInt("id_alumno"));
        a.setNombre(rs.getString("nombre"));
        a.setApellidos(rs.getString("apellidos"));
        a.setEdad(rs.getInt("edad"));
        a.setSexo(rs.getString("sexo"));
        a.setCorreo(rs.getString("correo"));
        lista.add(a);
    }
    return lista;
}
     */

    //3. Actualizar un alumno por su matricula

    public static void mostrarMatriculas() throws Exception {
        String sql  = "SELECT id_alumno, matricula, nombre, apellidos FROM Alumno";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery())
        {
            System.out.println("================ LISTA DE MATRICULAS Y SUS ALUMNOS ================");

            while (rs.next()) {
                int id = rs.getInt("id_alumno");
                String matricula = rs.getString("matricula");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");

                //%-4d	Imprime un número entero (d) ocupando 4 espacios, alineado a la izquierda.
                //%-10s	Imprime un texto (s) ocupando 10 espacios, alineado a la izquierda.

                System.out.printf("ID: %-4d | Matrícula: %-10s | Nombre: %-15s | Apellido: %-15s %n",
                        id, matricula, nombre, apellidos);
            }
            System.out.println("==================================================");
        }
    }

    public static int actualizarByMatricula(String matricula, String nuevoNombre, String nuevosApellidos, int nuevaEdad, char nuevoSexo, String nuevoCorreo) throws Exception {
        String sql = "UPDATE Alumno SET nombre = ?, apellidos = ?, edad = ?, sexo = ?, correo = ? WHERE matricula = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nuevoNombre);
            pstmt.setString(2, nuevosApellidos);
            pstmt.setInt(3, nuevaEdad);
            pstmt.setString(4, String.valueOf(nuevoSexo));
            pstmt.setString(5, nuevoCorreo);

            pstmt.setString(6, matricula); // El where val ultimo porque en la sentencia esta al ultimo

            return pstmt.executeUpdate();
        }
    }

    //4. Eliminar un alumno de la base de datos

    public static int eliminarByMatricula(String matricula) throws Exception {
        String sql = "DELETE FROM Alumno WHERE matricula = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            return pstmt.executeUpdate();
        }
    }

    //5. Mostrar cuantos hombres y mujeres hay en la base de datos

    public static void contarAlumnosPorSexo() throws Exception {
        String sql = "SELECT sexo, COUNT(*) AS total FROM Alumno GROUP BY sexo";

        try (Connection con = Conexion.getConexion();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            int totalHombres = 0;
            int totalMujeres = 0;

            System.out.println("\n================ ALUMNOS POR SEXO ================");

            while (rs.next()) {
                String sexo = rs.getString("sexo");
                int total = rs.getInt("total");

                if (sexo != null) {
                    // Limpiamos espacios en blanco con trim() y lo pasamos a mayúscula por seguridad
                    char letraSexo = sexo.trim().toUpperCase().charAt(0);

                    if (letraSexo == 'M') {
                        totalHombres = total;
                    } else if (letraSexo == 'F') {
                        totalMujeres = total;
                    }
                }
            }

            // Imprimimos los resultados finales
            System.out.println(" Hombres (M) : " + totalHombres);
            System.out.println(" Mujeres (F) : " + totalMujeres);
            System.out.println("=======================================================");
        }
    }

}
