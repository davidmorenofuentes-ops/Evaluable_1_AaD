package vista;
import BD.ConectorBD;
import controlador.controlAlmacen;
import model.Empleado;
import model.Pedido;
import model.Producto;
import utilidades.GestorJson;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        controlAlmacen control = new controlAlmacen();
        GestorJson gestor = new GestorJson();
        ConectorBD.getConexion();
        Scanner sc = new Scanner(System.in);

        int opcion;
        int mostrar;

        do{
         System.out.println("===MENU===");
         System.out.println("1. Importar productos");
         System.out.println("2. Agregar producto");
         System.out.println("3. Mostrar productos");
         System.out.println("4. Eliminar producto");
         System.out.println("5. Agregar empleado");
         System.out.println("6. Mostrar empleado");
         System.out.println("7. Crear pedido");
         System.out.println("8. Mostrar pedidos");
         System.out.println("0. Salir");
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Debe introducir un número.");
                sc.nextLine();
                opcion = -1;
            }
         switch(opcion){
             case 1:
                 ArrayList<Producto> productos=gestor.lectorJson();
                 control.importarProductos(productos);
                 break;
             case 2:
                 System.out.println("Introduzca id:");
                 int id=sc.nextInt();
                 sc.nextLine();
                 System.out.println("Introduzca nombre:");
                 String nombre=sc.nextLine();
                 System.out.println("Introduzca descripcion:");
                 String descripcion=sc.nextLine();
                 System.out.println("Introduzca precio:");
                 float precio=sc.nextFloat();
                 System.out.println("Introduzca cantidad:");
                 int cantidad=sc.nextInt();
                 sc.nextLine();
                 Producto producto = new Producto(id, nombre, descripcion, precio, cantidad);
                 control.insertarProducto(producto);
                 break;
             case 3:do{
                 System.out.println("1. Mostrar todos los productos");
                 System.out.println("2. Mostrar favoritos");
                 System.out.println("3. Mostrar productos<600€");
                 System.out.println("0. Salir");
                 try {
                     mostrar = sc.nextInt();
                     sc.nextLine();
                 } catch (InputMismatchException e) {
                     System.out.println("Debe introducir un número.");
                     sc.nextLine();
                     mostrar = -1;
                 }
                 switch(mostrar){
                     case 1:
                         control.mostrarProductos();
                         break;
                     case 2:
                         control.insertarFavoritos();
                         control.mostrarFavoritos();
                         break;
                     case 3:
                         control.mostrarBaratos();
                         break;
                     case 0: System.out.println("Volviendo al menu");
                         break;
                     default:System.out.println("Introduzca una opcion valida");
                 }
             }while(mostrar!=0);

                 break;
             case 4:
                 System.out.println("Introduzca el ID del producto que desea borrar:");
                 int idP = sc.nextInt();
                 sc.nextLine();
                 control.borrarProducto(idP);
                 break;
             case 5:
                 System.out.println("Introduzca el nombre del nuevo empleado: ");
                 String nombreE=sc.nextLine();
                 System.out.println("Introduzca el teléfono del nuevo empleado: ");
                 String telefonoE=sc.nextLine();
                 Empleado empleado = new  Empleado(nombreE, telefonoE);
                 control.introducirEmpleado(empleado);
                 break;
             case 6:
                 control.mostrarEmpleados();
                 break;
             case 7:
                 System.out.println("Introduzca el ID del empleado: ");
                 int idEmp = sc.nextInt();
                 sc.nextLine();
                 System.out.println("Introduzca el ID del producto: ");
                 int idP2 = sc.nextInt();
                 sc.nextLine();
                 Pedido pedido = new Pedido(idP2, idEmp);
                 control.crearPedido(pedido);
                 break;
             case 8:
                 control.mostrarPedidos();
                 break;
             case 0: System.out.println("Gracias");
                 break;
             default: System.out.println("Introduzca una opcion valida");
         }

        }while (opcion!=0);


    }
}
