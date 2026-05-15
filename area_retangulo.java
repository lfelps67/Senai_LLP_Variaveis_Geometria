import java.util.Scanner;

public class area_retangulo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite a base: ");
            double base = sc.nextDouble();
            System.out.print("Digite a altura: ");
            double altura = sc.nextDouble();
            
            double area = base * altura;
            System.out.println("Área do Retângulo: " + area);
        }
    }
}
 