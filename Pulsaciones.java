import java.util.Scanner;
public class CalculoPulsaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        double pulsaciones;
        System.out.print("buen dia usuario escribe tu edad: ");
        edad = sc.nextInt();
        pulsaciones = (220.0 - edad) / 10.0;
        System.out.println("gracias por usar este calculador tu resultado es:c");
        System.out.println("deberias de tener: " + pulsaciones + " pulsaciones por cada 10 segundos de ejercicio.");
        sc.close();
    }
}