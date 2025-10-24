import java.util.Scanner;
  class PresupuestoHospital {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        double presupuestoTotal;
        double ginecologia;
        double traumatologia;
        double pediatria;
        System.out.print("Escribe el monto del presupuesto total: ");
        presupuestoTotal = sc.nextDouble();
        if (presupuestoTotal > 0) {
            ginecologia = presupuestoTotal * 0.40;
            traumatologia = presupuestoTotal * 0.30;
            pediatria = presupuestoTotal * 0.30;
            System.out.println("Ginecologia " + ginecologia);
            System.out.println("Traumatologia " + traumatologia);
            System.out.println("Pediatria " + pediatria);
        }

        sc.close();
    }
}