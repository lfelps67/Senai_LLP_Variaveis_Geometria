import java.util.Scanner;

public class area_caixa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Comprimento: ");
        double a = sc.nextDouble();
        System.out.print("Largura: ");
        double b = sc.nextDouble();
        System.out.print("Altura: ");
        double c = sc.nextDouble();
        
        double area = 2 * (a*b + a*c + b*c);
        System.out.println("Área superficial da Caixa: " + area);
        sc.close;

    }
}
