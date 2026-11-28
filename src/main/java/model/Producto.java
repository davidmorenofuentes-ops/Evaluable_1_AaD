package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class Producto {

    private int id;
    private String title, description;
    private float price;
    private int stock;




    public void mostrarProducto(){

        System.out.println("ID: "+id);
        System.out.println("Nombre: "+title);
        System.out.println("Descripción: "+description);
        System.out.println("Precio: "+price);
        System.out.println("Stock: "+stock);
    }

}
