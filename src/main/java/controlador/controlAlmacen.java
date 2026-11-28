package controlador;

import BD.ConectorBD;
import model.Pedido;
import model.Producto;
import model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class controlAlmacen {

    private Connection conexion;


    public void importarProductos(ArrayList<Producto> productos) {
        for (Producto producto : productos) {
            insertarProducto(producto);
        }
    }


    public void insertarProducto(Producto producto){

        conexion = ConectorBD.getConexion();
        String query = String.format("INSERT INTO %s (%s,%s,%s,%s,%s) VALUES (?,?,?,?,?) %s",
                "productos", "id", "nombre", "descripcion", "precio", "cantidad",
                "ON DUPLICATE KEY UPDATE id = id;");
        try (PreparedStatement ps = conexion.prepareStatement(query)){
            ps.setInt(1, producto.getId());
            ps.setString(2, producto.getTitle());
            ps.setString(3, producto.getDescription());
            ps.setFloat(4, producto.getPrice());
            ps.setInt(5, producto.getStock());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar el producto con la base de datos");
        }
    }

    public void mostrarProductos(){
        conexion = ConectorBD.getConexion();
        String query = "SELECT * FROM productos";
        try (PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String descripcion = rs.getString("descripcion");
                float precio = rs.getFloat("precio");
                int cantidad = rs.getInt("cantidad");
                Producto producto = new Producto(id, nombre, descripcion, precio, cantidad);
                producto.mostrarProducto();
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los productos");
            e.printStackTrace();
        }
    }

    public void insertarFavoritos(){

        conexion = ConectorBD.getConexion();
        String query = String.format("INSERT INTO productos_fav (id_producto) SELECT p.id FROM productos p WHERE p.precio>1000"+
                " AND NOT EXISTS (SELECT 1 FROM productos_fav pf WHERE pf.id_producto = p.id)");
        try (PreparedStatement ps = conexion.prepareStatement(query)){
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar el producto con la base de datos");
        }
    }

    public void mostrarFavoritos(){
        conexion = ConectorBD.getConexion();
        String query = "SELECT p.* FROM productos p " +
                "INNER JOIN productos_fav pf ON p.id = pf.id_producto;";
        try (PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String descripcion = rs.getString("descripcion");
                float precio = rs.getFloat("precio");
                int cantidad = rs.getInt("cantidad");
                Producto producto = new Producto(id, nombre, descripcion, precio, cantidad);
                producto.mostrarProducto();
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los productos");
            e.printStackTrace();
        }
    }
    public void mostrarBaratos(){
        conexion = ConectorBD.getConexion();
    String query = "SELECT * FROM productos WHERE precio<600";
        try (PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String descripcion = rs.getString("descripcion");
                float precio = rs.getFloat("precio");
                int cantidad = rs.getInt("cantidad");
                Producto producto = new Producto(id, nombre, descripcion, precio, cantidad);
                producto.mostrarProducto();
            }
        }catch (SQLException e) {
            System.out.println("Error al consultar los productos");
        }
    }
    public void borrarProducto(Integer id) {
        conexion = ConectorBD.getConexion();

        String queryComprobar = "SELECT COUNT(*) FROM pedidos WHERE id_producto = ?";
        String queryBorrar = "DELETE FROM productos WHERE id = ?";

        try(PreparedStatement ps = conexion.prepareStatement(queryComprobar)) {

            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery()) {
                rs.next();

                if(rs.getInt(1) > 0) {
                    System.out.println("No se puede borrar: el producto tiene pedidos asociados.");
                    return;
                }
            }

            try (PreparedStatement psBorrar = conexion.prepareStatement(queryBorrar)) {
                psBorrar.setInt(1, id);

                int filas = psBorrar.executeUpdate();

                if(filas > 0) {
                    System.out.println("Producto eliminado correctamente.");
                }else {
                    System.out.println("No existe ningún producto con ese ID.");
                }
            }
        }catch (SQLException e) {
            System.out.println("Error al borrar el producto: " + e.getMessage());
        }
    }

    public void introducirEmpleado(Empleado empleado){
        conexion = ConectorBD.getConexion();
        String query = String.format("INSERT INTO %s(%s,%s) VALUES (?,?)","empleados", "nombre", "telefono");
        try(PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setString(1,empleado.getNombre());
            ps.setString(2,empleado.getTelefono());
            ps.executeUpdate();

        }catch (SQLException e ){
            System.out.println("Error al introducir empleado");
        }
    }

    public void mostrarEmpleados(){
        conexion = ConectorBD.getConexion();
        String query = "SELECT * FROM empleados";
        try (PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                Empleado empleado = new Empleado(id, nombre, telefono);
                empleado.mostrarEmpleado();
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar los empleados");
        }
    }

    public void crearPedido(Pedido pedido){
        conexion = ConectorBD.getConexion();
        String query = String.format("INSERT INTO %s(%s,%s) VALUES (?,?)","pedidos", "id_producto", "id_empleado");
        try(PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setInt(1, pedido.getIdProducto());
            ps.setInt(2, pedido.getIdEmpleado());
            ps.executeUpdate();

        }catch (SQLException e ){
            System.out.println("Error al crear pedido");
        }
    }

    public void mostrarPedidos(){
        conexion = ConectorBD.getConexion();
        String query = "SELECT * FROM pedidos";
        try(PreparedStatement ps = conexion.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int idProducto = rs.getInt("id_producto");
                int idEmpleado = rs.getInt("id_empleado");
                Pedido pedido = new Pedido(id, idProducto, idEmpleado);
                pedido.mostrarPedido();
            }
        }catch(SQLException e){
            System.out.println("Error al mostrar los pedidos");
        }
    }


}
