import java.util.Scanner;

class PromedioMaterias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double materia1;
        double materia2;
        double materia3;
        double promedio;
          System.out.print("Escribe la calificacion de la materia 1: ");
        materia1 = sc.nextDouble();
          System.out.print("Escribe la calificacion de la materia 2: ");
        materia2 = sc.nextDouble();
          System.out.print("Escribe la calificacion de la materia 3: ");
        materia3 = sc.nextDouble();
        promedio = (materia1 + materia2 + materia3) / 3.0;
          System.out.println("El promedio de las tres materias es: " + promedio);
        sc.close();
    }
}