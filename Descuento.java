import java.util.Scanner;
class TiendaDescuento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalCompra;
        double descuento;
        double totalPagar;
          System.out.print("ingresa el total de la compra: ");
        totalCompra = sc.nextDouble();
        descuento = totalCompra * 0.15;
        totalPagar = totalCompra - descuento;
          System.out.println("el descuento que se aplicara a la compra es");
          System.out.println("Total de la compra: " + totalCompra);
          System.out.println("Descuento 15%: " + descuento);
          System.out.println("Total a pagar: " + totalPagar);
          System.out.println("gracias por su compra");

        sc.close();
    }
}