package Tienda;

import java.util.List;
import java.util.ArrayList;

public class CarritoCompras {
    List<Producto> productos;

    public CarritoCompras(){
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p){
        productos.add(p);
    }

    public void vaciarCarrito(){
        productos.clear();
    }

    public void mostrarProductos(){
        if(productos.isEmpty()){
            System.out.println("El Carrito está vacío. Por favor agrega productos.");
        } else {
            System.out.println("Listado de productos:");
            for (Producto p : productos){
                p.mostrarInformacion();
            }
        }
    }

    public double calcularTotal(){
        double total = 0;
        if (!productos.isEmpty()) {
            for (Producto p : productos) {
                total += p.calcularPrecioFinal();
            }
        }
        return total;
    }
}
