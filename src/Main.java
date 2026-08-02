import Modelo.Conexion;

import java.sql.Connection;
import java.sql.SQLException;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar  = true;
    int opcion = 0;

    System.out.println("Bievenido al sistema de estacionamiento BD");
    while (continuar) {
        try{
            System.out.println("======= MENU =======");
            System.out.println("Escoga una opcion");
            System.out.println("1) Insertar un vehiculo\n2) Eliminar un vehiculo\n3) Mostrar los vehiculos en el estacionamiento\n4) Modificar vehiculos\n5) Vehiculos con mas horas\n6) Salir");
            opcion = teclado.nextInt();
        }
        catch (Exception e){
            teclado.nextLine();
            opcion = 0;
            System.out.println("Ingrese una opcion valida");
        }
        switch (opcion) {
            // agregar vehiculo a la bd
            case 1:

            break;
            // eliminar vehiculo de la bd
            case 2:

            break;
            // mostrar vehiculos en la bd
            case 3:

            break;
            // Modificar un vehiculo en la bd
            case 4:

            break;
            // Mostrar los vehiculos por tipo con mas horas
            case 5:

            break;
            // Salir
            case 6:
                System.out.println("Saliendo... Gracias!");
                continuar = false;
            break;
            default:
                System.out.println("Opcion ingresada incorrectamente");
            break;
        }
    }
}