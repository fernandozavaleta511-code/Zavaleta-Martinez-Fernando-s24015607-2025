import java.util.Scanner;
   class PromocionSupermercado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalCompra;
        int numeroAzar;
        double descuento;
        System.out.print("Escribe el total de la compra que se a echo: ");
        totalCompra = sc.nextDouble();
        System.out.print("numero escogido al azar: ");
        numeroAzar = sc.nextInt();
        if (numeroAzar < 74) {
            descuento = totalCompra * 0.15;
            System.out.println("El descuento es del 15%.");
        } else {
            descuento = totalCompra * 0.20;
            System.out.println("El descuento es del 20%.");
        }
        System.out.println("La cantidad descontada es: " + descuento);
        System.out.println("El total a pagar es: " + (totalCompra - descuento));

        sc.close();
    }
}