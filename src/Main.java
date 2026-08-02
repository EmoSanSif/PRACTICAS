import Modelo.Conexion;
import Modelo.Vehiculo;

import java.sql.Connection;
import java.sql.SQLException;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar  = true;
    int opcion = 0;
    int opc_v = 0;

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
                try{
                    System.out.println("Ingrese la cantidad de horas que lleva el vehiculo estacionado");
                    int hor = teclado.nextInt();
                    System.out.println("Ingrese la placa del vehiculo");
                    String placa = teclado.next();

                    String tipo = "-";
                    System.out.println("Escoga una opcion acorde al tipo de su vehiculo");
                    System.out.println("1) Carro\n2) Moto\n3) Camion");
                    opc_v = teclado.nextInt();
                    switch (opc_v){
                        case 1:
                            tipo = "carro";
                        break;
                        case 2:
                            tipo = "moto";
                        break;
                        case 3:
                            tipo = "camion";
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }

                    System.out.println("Ingrese la marca del vehiculo");
                    String marca = teclado.next();
                    System.out.println("Ingrese el modelo del vehiculo");
                    String modelo = teclado.next();

                    Vehiculo.agregarVehiculo(hor, placa, marca, modelo, tipo);
                    System.out.println("Vehiculo agregado exitosamente");
                }
                catch (Exception e){
                    teclado.nextLine();
                    System.out.println("Error al ingresar los datos, operacion cancelada " + e.getMessage());
                }
            break;
            // eliminar vehiculo de la bd
            case 2:
                int opc_confirmar = 0;
                try{
                    System.out.println("Ingrese la placa del vehiculo que desea eliminar del estacionamiento");
                    String placa = teclado.next();

                    System.out.println("Seguro que deseas eliminar el vehiculo con la placa: " + placa + "?");
                    System.out.println("1) Si\n2) No");
                    opc_confirmar = teclado.nextInt();
                    switch (opc_confirmar){
                        case 1:
                            Vehiculo.eliminarVehiculo(placa);
                            System.out.println("Vehiculo eliminado exitosamente");
                        break;
                        case 2:
                            System.out.println("Operacion cancelada");
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                        break;
                    }
                }
                catch (Exception e){
                    teclado.nextLine();
                    System.out.println("Opcion ingresada incorrectamente, operacion cancelada " + e.getMessage());
                }


            break;
            // mostrar vehiculos en la bd
            case 3:
                try {
                    Vehiculo.mostrarVehiculos();
                } catch (Exception e) {
                    System.out.println( e.getMessage());
                }
                break;
            // Modificar un vehiculo en la bd
            case 4:
                try{
                    System.out.println("Ingrese la placa del vehiculo a modificar sus datos ");
                    String n_placa = teclado.next();

                    System.out.println("Ingrese la cantidad de horas que lleva el nuevo vehiculo estacionado");
                    int n_hor = teclado.nextInt();


                    String n_tipo = "-";
                    System.out.println("Escoga una opcion acorde al tipo de su nuevo vehiculo");
                    System.out.println("1) Carro\n2) Moto\n3) Camion");
                    opc_v = teclado.nextInt();
                    switch (opc_v){
                        case 1:
                            n_tipo = "carro";
                            break;
                        case 2:
                            n_tipo = "moto";
                            break;
                        case 3:
                            n_tipo = "camion";
                            break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, operacion cancelada");
                            break;
                    }

                    System.out.println("Ingrese la marca del nuevo vehiculo");
                    String n_marca = teclado.next();
                    System.out.println("Ingrese el modelo del nuevo vehiculo");
                    String n_modelo = teclado.next();

                    Vehiculo.actualizarVehiculo(n_hor, n_placa, n_marca, n_modelo, n_tipo);
                    System.out.println("Vehiculo modificado exitosamente");
                }
                catch (Exception e){
                    teclado.nextLine();
                    System.out.println("Error al ingresar los datos, operacion cancelada " + e.getMessage());
                }
            break;
            // Mostrar los vehiculos por tipo con mas horas
            case 5:
                try {
                    System.out.println("\n--- BUSCANDO LOS VEHÍCULOS CON MÁS HORAS ---");
                    try {
                        Vehiculo.mostrarVehiculoMayorHoras("carro");
                        Vehiculo.mostrarVehiculoMayorHoras("moto");
                        Vehiculo.mostrarVehiculoMayorHoras("camion");
                    } catch (Exception e) {
                        System.out.println(" Error: " + e.getMessage());
                    }
                } catch (Exception e) {
                    System.out.println( e.getMessage());
                }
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