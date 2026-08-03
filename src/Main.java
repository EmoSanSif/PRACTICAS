import Modelo.Conexion;
import Modelo.Cuenta;

import java.sql.Connection;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar = true;
    int opcion = 0;
    int opc_p = 0;
    int opc_confirmar = 0;
    int opc_mostrar = 0;
    int opc_cambiar = 0;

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
                try{
                    System.out.println("Ingrese el nombre de la cuenta que desea eliminar");
                    String nom = teclado.next();
                    System.out.println("Seguro que desea eliminar la cuenta: " + nom);
                    System.out.println("1) Si\n2) No");
                    opc_confirmar = teclado.nextInt();
                    switch(opc_confirmar){
                        case 1:
                            Cuenta.eliminarCuenta(nom);
                            System.out.println("Cuenta eliminada exitosamente");
                        break;
                        case 2:
                            System.out.println("Operacion cancelada");
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }
                }
                catch(Exception e){
                    teclado.nextLine();
                    opc_confirmar = 0;
                    System.out.println("Hubo un error al eliminar la cuenta, intentelo de nuevo " + e.getMessage());
                }
            break;
            //Mostrar cuentas por tipo de plan
            case 3:
                try{
                    System.out.println("Escoga el plan de las cuentas que desea ver");
                    System.out.println("1) Graits\n2) Estandar\n3) Premiun");
                    opc_mostrar = teclado.nextInt();
                    switch(opc_mostrar){
                        case 1:
                            Cuenta.mostrarCuentasPorPlan("gratis");
                        break;
                        case 2:
                            Cuenta.mostrarCuentasPorPlan("estandar");
                        break;
                        case 3:
                            Cuenta.mostrarCuentasPorPlan("premiun");
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }
                }
                catch(Exception e){
                    teclado.nextLine();
                    opc_mostrar = 0;
                    System.out.println("Hubo un error al mostrar las cuentas, intentelo de nuevo " + e.getMessage());
                }
            break;
            //Modificar el plan de una cuenta
            case 4:
                try{
                    System.out.println("Ingrese el nombre de la cuenta que desea cambiar de plan");
                    String nomb = teclado.next();
                    System.out.println("Escoga el nuevo plan de la cuenta: " + nomb);
                    System.out.println("1) Graits\n2) Estandar\n3) Premiun");
                    String n_plan = "-";
                    opc_cambiar = teclado.nextInt();
                    switch(opc_cambiar){
                        case 1:
                            n_plan = "gratis";
                        break;
                        case 2:
                            n_plan = "estandar";
                        break;
                        case 3:
                            n_plan = "premiun";
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }
                    Cuenta.modificarCuenta(nomb, n_plan);
                    System.out.println("Cuenta modificada exitosamente");
                }
                catch(Exception e){
                    teclado.nextLine();
                    System.out.println("Hubo un error al cambiar de plan, intentelo de nuevo " + e.getMessage());
                }
            break;
            //Cantidad de cuentas en cada tipo de plan
            case 5:
                try{
                    Cuenta.contarCuentas();
                }
                catch(Exception e){
                    System.out.println("Hubo un error al mostrar la cantidad de cuentas, intentelo de nuevo " + e.getMessage());
                }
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