import Modelo.Conexion;
import Modelo.Paquete;

import java.sql.Connection;

void main() {
    Scanner teclado = new Scanner(System.in);
    boolean continuar = true;
    int opcion = 0;
    int opc_tipo = 0;

    System.out.println("Bienvenido a la paqueteria Coyote Theory!");
    do{
        try{
            System.out.println("========== MENU ===========");
            System.out.println("Escoga una opcion del mmenu");
            System.out.println("1) Agregar un paquete\n2) Eliminar un paquete\n3) Mostrar paquetes por tipo de envio\n4) Actualizar un paquete\n5) Cantidad de paquetes en la paqueteria\n6) Salir");
            opcion = teclado.nextInt();
        }
        catch(Exception e){
            teclado.nextLine();
            opcion = 0;
            System.out.println("Ingrese un numero porfavor ");
        }
        switch(opcion){
            // Agregar paquete
            case 1:
                boolean tipo_envio = true;

                System.out.println("Ingrese el numero del paquete");
                String num_paquete = teclado.next();
                System.out.println("Ingrese el peso del paquete (kg)");
                int peso = teclado.nextInt();
                System.out.println("Ingrese el nombre de destino");
                String destino = teclado.next();

                String envio = "estandar";
                while (tipo_envio){
                    System.out.println("Seleccione el tipo de envio ");
                    System.out.println("1) Envio estandar\n2) Envio express\n3) Envio internacional");

                    try {
                        opc_tipo = teclado.nextInt();
                        if(opc_tipo == 1){
                            envio = "estandar";
                            tipo_envio = false;
                        }
                        else if(opc_tipo == 2){
                            envio = "express";
                            tipo_envio = false;
                        }
                        else if(opc_tipo == 3){
                            envio = "internacional";
                            tipo_envio = false;
                        }
                        else{
                            System.out.println("Ingrese un numero valido (1,2,3)");
                            tipo_envio = true;
                        }
                    }
                    catch(Exception e){
                        teclado.nextLine();
                        System.out.println("Escoga una opcion del menu");
                        tipo_envio = true;
                    }
                }

                try {
                    Paquete.crearPaquete(num_paquete, peso, destino, envio);
                    System.out.println("Paquete agregado correctamente");
                } catch (Exception e) {
                    teclado.nextLine();
                    System.out.println(e.getMessage());;
                }

            break;

            // Eliminar paquete
            case 2:
                System.out.println("Ingrese el numero del paquete");
                String num = teclado.next();

                try{
                    System.out.println("Seguro que quiere eliminar el paquete: " + num + "?");
                    System.out.println("1) Si\n2) No\n");
                    int confirmacion = teclado.nextInt();

                    switch(confirmacion){
                        case 1:
                            Paquete.eliminarPaquete(num);
                            System.out.println("Paquete eliminado con exito");
                        break;
                        case 2:
                            System.out.println("Operacion cancelada");
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, Operacion cancelada");
                        break;
                    }
                }
                catch(Exception e){
                    teclado.nextLine();
                    System.out.println("Ingrese un numero valido (1,2) " + e.getMessage());
                }

            break;

            // Mostrar paquetes
            case 3:
                String tipo = "-";
                int opc = 0;
                try{
                    System.out.println("Escoga el tipo de envio de los paquetes que desea ver");
                    System.out.println("1) Estandar\n2) Express\n3) Internacional");
                    opc = teclado.nextInt();
                    switch(opc){
                        case 1:
                            tipo = "estandar";
                        break;
                        case 2:
                            tipo = "express";
                        break;
                        case 3:
                            tipo = "internacional";
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, Operacion cancelada");
                        break;
                    }
                    Paquete.mostrarPaquetes(tipo);
                }
                catch(Exception e){
                    teclado.nextLine();
                    System.out.println("Ingrese un numero valido (1,2,3) " + e.getMessage());
                }

            break;

            // Actualizar paqute
            case 4:

                try{
                    System.out.println("Ingrese el numero del paquete que desea modificar sus datos");
                    String numero = teclado.next();
                    System.out.println("Ingrese el nuevo peso (kg) del paquete");
                    int peso_nuevo = teclado.nextInt();
                    System.out.println("Ingrese el nuevo nombre del destino del paquete");
                    String nuevo_destino = teclado.next();

                    System.out.println("Escoga el nuevo tipo de envio del paquete");
                    System.out.println("1) Estandar\n2) Express\n3) Internacional");
                    int opcion_4 = teclado.nextInt();
                    String nuevo_envio = "-";
                    switch(opcion_4){
                        case 1:
                            nuevo_envio = "estandar";
                        break;
                        case 2:
                            nuevo_envio = "express";
                        break;
                        case 3:
                            nuevo_envio = "internacional";
                        break;
                        default:
                            System.out.println("Opcion ingresada incorrectamente, Operacion cancelada");
                        break;
                    }
                    Paquete.actualizarPaquete(numero, peso_nuevo, nuevo_destino, nuevo_envio);
                    System.out.println("Paquete modificado correctamente");
                }
                catch(Exception e){
                    System.out.println("Operacion cancelada ingrese los datos correctamente " + e.getMessage());
                }

            break;

            // Cantidad de paquetes
            case 5:
                try{
                    Paquete.contarPaquetes();
                }
                catch(Exception e){
                    teclado.nextLine();
                    System.out.println("Error al contar en la BD " + e.getMessage());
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

    } while (continuar);

}