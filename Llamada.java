import java.util.Scanner;
  class CostoLlamada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutos;
        double totalPagar;
        System.out.print("Escribe el total de minutos de la llamada: ");
        minutos = sc.nextInt();
        if (minutos <= 3) {
            totalPagar = 10.00;
        } else {
            int minutosAdicionales = minutos - 3;
            totalPagar = 10.00 + (minutosAdicionales * 1.00);
        }
        System.out.println("El total a pagar por la llamada es: " + totalPagar);

        sc.close();
    }
}