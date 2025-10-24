import java.util.Scanner;
class CalificacionLetrasCorto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota;
        System.out.print("Escribe la nota 0.0 minima - 5.0 maxima");
        nota = sc.nextDouble();
        System.out.println("tu calificacion es:");
        if (nota < 0.0 || nota > 5.0) {
            System.out.println("opcion no valida la nota debe estar entre 0.0 y 5.0.");
        } else if (nota <= 1.0) {
            System.out.println("cPesimo");
        } else if (nota <= 2.0) {
            System.out.println("Mal");
        } else if (nota <= 2.9) {
            System.out.println("Regular");
        } else if (nota <= 4.0) {
            System.out.println("Bien");
        } else {
            System.out.println("Excelente");
        }
        sc.close();
    }
}