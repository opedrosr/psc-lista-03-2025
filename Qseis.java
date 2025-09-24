import java.util.Random;
import java.util.Scanner;

public class Qseis {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Sorteador de Números");
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = scanner.nextInt();
        
        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = scanner.nextInt();

        int menorNumero, maiorNumero;

        
        if (numero1 < numero2) {
            menorNumero = numero1;
            maiorNumero = numero2;
        } else {
            menorNumero = numero2;
            maiorNumero = numero1;
        }
        
        
        int numeroSorteado = random.nextInt(maiorNumero - menorNumero + 1) + menorNumero;

        
        if (numeroSorteado % 2 == 0) {
            System.out.println("\nO número sorteado foi: " + numeroSorteado);
            System.out.println("O número " + numeroSorteado + " é par.");
        } else {
            System.out.println("\nO número sorteado foi: " + numeroSorteado);
            System.out.println("O número " + numeroSorteado + " é ímpar.");
        }
        
        scanner.close();
    }
}