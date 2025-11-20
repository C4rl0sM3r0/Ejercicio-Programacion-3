import Tienda.CarritoCompras;
import Tienda.ProductoDigital;
import Tienda.ProductoFisico;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Tarea #07 - Solución"));
    System.out.println("CARRITO DE COMPRAS");

    //AGREGO productos físicos y digitales.
    ProductoFisico laptop = new ProductoFisico( "Laptop Gamer",120.00, 25.0, 12.0);
    ProductoFisico smartphone = new ProductoFisico( "Smartphone",80.00, 15.0, 12.0);
    ProductoDigital curso = new ProductoDigital( "Curso Java Avanzado",50.0, 10.0);
    ProductoDigital ebook = new ProductoDigital( "Ebook Clean Code",20.0, 2.0);

    //crea un objeto de la clase carrito de compras:
    CarritoCompras carrito = new CarritoCompras();

    //agrego cada producto al carrito
    carrito.agregarProducto(laptop);
    carrito.agregarProducto(smartphone);
    carrito.agregarProducto(curso);
    carrito.agregarProducto(ebook);

    //Mostrar el carrito y su contenid:
    carrito.mostrarProductos();

    //Total general
    System.out.printf("El total a pagar es %.2f", carrito.calcularTotal());

    //Vaciar el carrito y demostrar que queda vacío.
    carrito.vaciarCarrito();
    System.out.println("\nCarrito vaciado.");
    carrito.mostrarProductos();

}
