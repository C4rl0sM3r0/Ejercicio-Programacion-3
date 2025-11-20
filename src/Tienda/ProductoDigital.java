package Tienda;

public class ProductoDigital extends Producto implements DescuentoAplicado {

    double costoLicencia;

    public ProductoDigital(String nombre, double precioBase, double costoLicencia) {
        super(nombre, precioBase); // ORDEN CORRECTO
        this.costoLicencia = costoLicencia;
    }

    @Override
    public double calcularPrecioFinal() {
        return this.precioBase + this.costoLicencia;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double nuevoValor = this.precioBase * porcentaje / 100;
        setPrecioBase(this.precioBase - nuevoValor);
        return calcularPrecioFinal();
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.printf(
                "Tipo: Digital | Costo licencia: %.2f | Precio final: %.2f%n",
                this.costoLicencia,
                calcularPrecioFinal()
        );
    }
}
