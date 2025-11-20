package Tienda;

public class ProductoFisico extends Producto {

    private double costoEnvio;
    private double impuestoIVA;

    public ProductoFisico(String nombre, double precioBase, double costoEnvio, double impuestoIVA) {
        super(nombre, precioBase);
        this.costoEnvio = costoEnvio;
        this.impuestoIVA = impuestoIVA;
    }

    @Override
    public double calcularPrecioFinal() {
        double iva = precioBase * impuestoIVA / 100;
        return precioBase + iva + costoEnvio;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();

        System.out.printf(
                "Tipo: Físico | Costo envío: %.2f | IVA: %.2f | Precio final: %.2f%n",
                costoEnvio,
                precioBase * impuestoIVA / 100,
                calcularPrecioFinal()
        );
    }
}
