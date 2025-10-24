import java.util.Scanner;
public class Numeros{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa tres números: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a == b && b == c) {
            System.out.println("Los tres números son iguales.");
        } else {
            int mayor = a, menor = a;
            if (b > mayor) mayor = b;
            if (c > mayor) mayor = c;
            if (b < menor) menor = b;
            if (c < menor) menor = c;
            double promedio = (a + b + c) / 3;
            System.out.println("el numero mayor es: " + mayor);
            System.out.println("el numero menor es: " + menor);
            System.out.println("el promedio: " + promedio);
        }
        sc.close();
    }
}
