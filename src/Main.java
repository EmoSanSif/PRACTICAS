import Modelo.Alumno;
import Modelo.Conexion;
import java.sql.Connection;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar = true;
    int opcion = 0;

    System.out.println("Bienvenido al programa de la base de datos Alumnos");
    do{
        try{
            System.out.println("Escoga una opcion: ");
            System.out.println("1) Agregar Alumno\n2) Mostrar todos los Alumnos\n3) Modificar datos de un alumno\n4) Eliminar alumno\n5) Mostrar cantidad de alumnos hombre y mujer\n6) Salir");
            opcion = teclado.nextInt();
        }
        catch(Exception e){
            teclado.nextLine();
            System.out.println("Ingrese un numero porfavor");
            opcion = 0;
        }
        switch(opcion){

            // Agregar alumnos a la base de datos
            case 1:
                try{
                    System.out.println("Ingrese la matricula del alumno: ");
                    String matricula = teclado.next();
                    System.out.println("Ingrese el nombre del alumno: ");
                    String nombre = teclado.next();
                    System.out.println("Ingrese el apellido del alumno: ");
                    String apellidos = teclado.next();
                    System.out.println("Ingrese la edad del alumno: ");
                    int edad = teclado.nextInt();
                    System.out.println("Ingrese el sexo del alumno (M/F): ");
                    char sexo = teclado.next().charAt(0);
                    teclado.nextLine();
                    System.out.println("Ingrese el correo del alumno: ");
                    String correo = teclado.next();

                    Alumno.saveAlumno(matricula,nombre,apellidos,edad,sexo,correo);
                    System.out.println("Alumno agregado correctamente");
                }
                catch(Exception e){
                    System.out.println("Ingrese todo correctamente " + e.getMessage());
                }

            break;

            // Mostrar todos los alumnos de la base de datos
            case 2:
                try {
                    Alumno.mostrarAlumnos();
                }
                catch (Exception e) {
                    throw new RuntimeException(e);
                }

            break;

            // Modificar datos de un alumno de la base de datos por su matricula
            // Escoge una matricula y a ese alumno escogido se le cambian todos los datos
            case 3:
                try{
                    Alumno.mostrarMatriculas();
                }
                catch(Exception e){
                    throw new RuntimeException(e);
                }

                try{
                    System.out.print("Ingrese la matrícula del alumno a modificar: ");
                    String mat = teclado.next();

                    System.out.print("Ingrese el nuevo nombre: ");
                    String nom = teclado.next();

                    System.out.print("Ingrese el nuevo apellido: ");
                    String ape = teclado.next();

                    System.out.print("Ingrese la nueva edad: ");
                    int edad = teclado.nextInt();

                    System.out.print("Ingrese el nuevo sexo (M/F): ");
                    char sexo = teclado.next().charAt(0);
                    teclado.nextLine();

                    System.out.print("Ingrese el nuevo correo: ");
                    String correo = teclado.next();

                    Alumno.actualizarByMatricula(mat,nom,ape,edad,sexo,correo);
                    System.out.println("Alumno actualizado correctamente");
                }
                catch(Exception e){
                    System.out.println("Ingrese los datos correctamente " + e.getMessage());
                }


            break;

            // Eliminar a un alumno de la base de datos
            case 4:
                try{
                    Alumno.mostrarMatriculas();
                }
                catch(Exception e){
                    throw new RuntimeException(e);
                }

                try {
                    System.out.print("Ingrese la matricula del alumno a eliminar: ");
                    String matricula = teclado.next();

                    Alumno.eliminarByMatricula(matricula);
                    System.out.println("Alumno eliminado correctamente");
                }
                catch(Exception e){
                    System.out.println("Ingrese los datos correctamente " + e.getMessage());
                }
            break;

            // Mostrar cuantos alumnos que sean hombres y mujeres
            case 5:
                try{
                    Alumno.contarAlumnosPorSexo();
                }
                catch(Exception e){
                    System.out.println("Error al buscar en la base de datos: " + e.getMessage());
                }
                
            break;

            // Salir
            case 6:
                System.out.println("Saliendo... Gracias!!");
                continuar = false;
            break;
            default:
                System.out.println("Opcion ingresada incorrectamente");
            break;
        }

    }while (continuar);

}