import java.util.Scanner;

public class area_circulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o raio: ");
        double raio = sc.nextDouble();
        
        double area = Math.PI * Math.pow(raio, 2);
        System.out.printf("Área do Círculo: %.2f%n", area);
        sc.close();
    }
}
