import java.util.Scanner;
public class CalcularEdad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int añoActual;
        int añoNacimiento;
        int edad;
        System.out.print("ingresa el año en el que estamos: ");
        añoActual = sc.nextInt();
        System.out.print("cual fue el año en que naciste: ");
        añoNacimiento = sc.nextInt();
        edad = añoActual - añoNacimiento;
        System.out.println("gracias por usar este calculador de edad tu edad es");
        System.out.println("Tienes " + edad + " años.");
        sc.close();
    }
}