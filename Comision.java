import java.util.Scanner;
class ComisionesVendedor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double comisionTotal = 0;
        double venta;
        double comisionVenta;
        int contador = 1;
        while (contador <= 4) {
            System.out.print("ingresa el valor de tus ventas " + contador + ": ");
            venta = sc.nextDouble();
            if (venta <= 10000000) {
                comisionVenta = venta * 0.02;
            } else if (venta < 15000000) {
                comisionVenta = venta * 0.04;
            } else {
                comisionVenta = venta * 0.10;
            }
            System.out.println("Comision por esta venta: " + comisionVenta);
            comisionTotal = comisionTotal + comisionVenta;
            contador = contador + 1;
        }
        System.out.println("tu comision total por las 4 ventas es: " + comisionTotal);c
        sc.close();
    }
}