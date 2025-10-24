import java.util.Scanner;
class CirculoRadio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radio;
        double pi = 3.1416;
        System.out.print("Buen día estudiante escribe el valor del radio: ");
        radio = sc.nextDouble();
        double longitud = 2 * pi * radio;
        double area = pi * radio * radio;
        System.out.println("tu resultado es:");
        System.out.println("La longitud de la circunferencia es: " + longitud);
        System.out.println("El área del círculo es: " + area);
        System.out.println("gracias");
        sc.close();
    }
}
