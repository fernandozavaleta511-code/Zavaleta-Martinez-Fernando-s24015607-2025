import java.util.Scanner;
  class ParNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe un numero: ");
        int numero = sc.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El numero " + numero + " es Par.");
        } else {
            System.out.println("El numero " + numero + " es Non.");
        }
        sc.close();
    }
}