import java.util.Scanner;
class NumeroPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int contador = 2;
        int esPrimo = 1; 
        System.out.print("Escribe un numero: ");
        numero = sc.nextInt();
        if (numero < 2) {
            esPrimo = 0; 
        } else {
            while (contador < numero) {
                if (numero % contador == 0) {
                    esPrimo = 0;
                    break; 
                }
                contador = contador + 1;
            }
        }
        if (esPrimo == 1) {
            System.out.println("El numero " + numero + " es Primo.");
        } else {
            System.out.println("El numero " + numero + " no es Primo.");
        }
        sc.close();
    }
}