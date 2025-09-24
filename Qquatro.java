import java.util.Scanner;

public class Qquatro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final double PI = 3.141592;

        System.out.println("--- Calculadora Geométrica ---");
        System.out.println("Escolha uma operação:");
        System.out.println("1: Calcular o perímetro do círculo");
        System.out.println("2: Calcular a área do círculo");
        System.out.println("3: Calcular o volume da esfera");
        
        System.out.print("\nDigite o código da operação: ");
        int codigoOperacao = scanner.nextInt();

        System.out.print("Digite o valor do raio: ");
        double raio = scanner.nextDouble();

        switch (codigoOperacao) {
            case 1:
                double perimetro = 2 * PI * raio;
                System.out.println("\nPerímetro do círculo: " + perimetro);
                break;
            case 2:
                double area = PI * Math.pow(raio, 2);
                System.out.println("\nÁrea do círculo: " + area);
                break;
            case 3:
                double volume = (4.0 / 3.0) * PI * Math.pow(raio, 3);
                System.out.println("\nVolume da esfera: " + volume);
                break;
            default:
                System.out.println("\nErro: Código de operação inválido!");
                break;
        }

        scanner.close();
    }
}