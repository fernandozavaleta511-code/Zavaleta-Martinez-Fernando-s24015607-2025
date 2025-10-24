import java.util.Scanner;

public class Inversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);      
        double capital;
        double ganancia;
        double totalFinal;
        System.out.print("buen día, escribe monto que deseas invertir: ");
        capital = sc.nextDouble();
        ganancia = capital * 0.02;
        totalFinal = capital + ganancia;
        System.out.println("tu ganancia sería");
        System.out.println("monto que has invertido: " + capital);
        System.out.println("Ganancia después de un mes 2%: " + ganancia);
        System.out.println("monto total al final del mes: " + totalFinal);
        sc.close();
    }
}