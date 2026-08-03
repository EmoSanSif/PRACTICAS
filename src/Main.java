import Modelo.Conexion;
import Modelo.Cuenta;

import java.sql.Connection;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar = true;
    int opcion = 0;
    int opc_p = 0;

    System.out.println("Bienvenido al servicio de Streaming SALAS");
    do{
        try{
            System.out.println("======= MENU =======");
            System.out.println("Escoga una opcion del menu");
            System.out.println("1) Agregar una cuenta\n2) Eliminar una cuenta\n3) Mostrar cuentas en el servicio\n4) Cambiar de plan en una cuenta\n5) Cantidad de cuentas en el servicio\n6) Salir");
            opcion = teclado.nextInt();
        }
        catch(Exception e){
            teclado.nextLine();
            opcion = 0;
            System.out.println("Ingrese una opcion valida " + e.getMessage());
        }
        switch(opcion){
            // Agregar una cuenta
            case 1:
                try{
                    System.out.println("Ingrese el nombre de la cuenta");
                    String nombre = teclado.next();
                    System.out.println("Ingrese el usuario");
                    String usuario = teclado.next();
                    System.out.println("Escoga un plan para la cuenta");
                    System.out.println("1) Freemiun\n2) Estandar\n3) Premiun");
                    opc_p = teclado.nextInt();
                    String plan = "-";
                    switch(opc_p){
                        case 1:
                            plan = "gratis";
                        break;
                        case 2:
                            plan = "estandar";
                        break;
                        case 3:
                            plan = "premiun";
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }
                    Cuenta.agregarCuenta(nombre, usuario, plan);
                    System.out.println("Cuenta agregada exitosamente");
                }
                catch(Exception e){
                    teclado.nextLine();
                    opc_p = 0;
                    System.out.println("Hubo un error al agregar la cuenta, intentelo de nuevo " + e.getMessage());
                }
            break;
            //Eliminar una cuenta
            case 2:

            break;
            //Mostrar cuentas
            case 3:

            break;
            //Modificar el plan de una cuenta
            case 4:

            break;
            //Cantidad de cuentas en cada tipo de plan
            case 5:

            break;
            //Salir
            case 6:
                System.out.println("Saliendo... Gracias!");
                continuar = false;
            break;
            default:
                System.out.println("Opcion ingresada incorrectamente");
            break;
        }
    }while(continuar);
}