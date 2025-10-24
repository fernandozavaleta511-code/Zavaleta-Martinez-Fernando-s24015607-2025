import java.util.Scanner;
public class ConvertidorTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double centigrados;
        double fahrenheit;
        double absoluta;
            System.out.print("Escribe la temperatura en grados centigrados que deseas convertir: ");
        centigrados = sc.nextDouble();
        fahrenheit = (centigrados * 9.0 / 5.0) + 32;
        absoluta = centigrados + 273.15;
            System.out.println("la conversion es:");
            System.out.println("los grados Fahrenheit: " + fahrenheit);
            System.out.println("la temperatura Absoluta es: " + absoluta);
            System.out.println("Gracias por usar este convertidor");
        sc.close();
    }
}