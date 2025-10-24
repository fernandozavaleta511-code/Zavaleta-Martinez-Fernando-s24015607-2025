import java.util.Scanner;
public class EcuacionCuadraticaCorta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b, c;
        double discriminante;
        System.out.print("Escribe el coeficiente A: ");
        a = sc.nextDouble();
        System.out.print("Escribe el coeficiente B: ");
        b = sc.nextDouble();
        System.out.print("Escribe el coeficiente C: ");
        c = sc.nextDouble();
        discriminante = (b * b) - (4 * a * c);
        if (a == 0) {
            System.out.println("Error: A no puede ser 0, no es cuadratica.");
        } else if (discriminante < 0) {
            System.out.println("Error: La ecuacion tiene raices imaginarias.");   
        } else {
            System.out.println("La raiz x1 es: " + ((-b + Math.sqrt(discriminante)) / (2 * a)));
            System.out.println("La raiz x2 es: " + ((-b - Math.sqrt(discriminante)) / (2 * a)));
        }       
        sc.close();
    }
}
        