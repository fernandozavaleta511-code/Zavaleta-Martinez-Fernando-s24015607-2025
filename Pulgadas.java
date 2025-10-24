import java.util.Scanner;
public class ConvertidorMetros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double metros;
        do {
            System.out.print(" buen dia alumno uv ingresa la cantidad de metros: ");
            metros = sc.nextDouble();
            if (metros < 0) {
                System.out.println("hay un error, el numero no puede ser negativo.");
            }
        } while (metros < 0); 
        double totalPulgadas = metros * (1 / 0.0254);
        int pies = (int) (totalPulgadas / 12);
        double pulgadasSobrantes = totalPulgadas % 12;
        System.out.println("gracias por usar el convertidor el resultado es:");
        System.out.println(metros + " metros son: " + pies + " pies y " + pulgadasSobrantes + " pulgadas.");      
        sc.close();
    }
}