import java.util.Scanner;

class PorcentajeEstudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hombres;
        int mujeres;
        int total;
        double porcentajeHombres;
        double porcentajeMujeres;
        System.out.print("cuantas alumnas mujeres hay: ");
        mujeres = sc.nextInt();
        System.out.print("cuantos alumnos hombres hay: ");
        hombres = sc.nextInt();
        total = hombres + mujeres;
        porcentajeHombres = (hombres * 100.0) / total;
        porcentajeMujeres = (mujeres * 100.0) / total;
        if (total > 0) {
            System.out.println("El resultado de porcentaje de hombres y mujeres es:");
            System.out.println("Porcentaje de hombres: " + porcentajeHombres + "%");
            System.out.println("Porcentaje de mujeres: " + porcentajeMujeres + "%");
        }
        sc.close();
    }
}
