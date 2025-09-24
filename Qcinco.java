import java.util.Scanner;

public class Qcinco {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("  Calculadora   ");
        System.out.print("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();
        
        System.out.print("Digite o símbolo da operação (+, -, *, /, ^): ");
        char operacao = scanner.next().charAt(0);
        
        double resultado = 0;
        boolean operacaoValida = true;
        
        switch (operacao) {
            case '+':
                resultado = numero1 + numero2;
                break;
            case '-':
                resultado = numero1 - numero2;
                break;
            case '*':
                resultado = numero1 * numero2;
                break;
            case '/':
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                    operacaoValida = false;
                }
                break;
            case '^':
                resultado = Math.pow(numero1, numero2);
                break;
            default:
                System.out.println("Erro: Símbolo da operação inválido.");
                operacaoValida = false;
                break;
        }
        
        if (operacaoValida) {
            System.out.println("\nResultado: " + resultado);
        }
        
        scanner.close();
    }
}