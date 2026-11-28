package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    private int id;
    private int idProducto;
    private int idEmpleado;


    public Pedido(int idProducto, int idEmpleado) {
        this.idProducto = idProducto;
        this.idEmpleado = idEmpleado;
    }

    public void mostrarPedido(){
        System.out.println("ID Pedido: " + id);
        System.out.println("ID Producto: " + idProducto);
        System.out.println("ID Empleado: " + idEmpleado);
        System.out.println("--------");
    }
}
