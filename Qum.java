import java.util.Scanner;
public class Qum{
    public static void main ( String [] args) {
        double numUm, numDois, numTres, media;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        numUm = sc.nextDouble();
        System.out.println("Digite outro numero: ");
        numDois = sc.nextDouble();
        System.out.println("Digite outro numero: ");
        numTres = sc.nextDouble();

        double maior = numUm;
        if (numDois> maior) {
            maior = numDois;
        }
        if (numTres> maior) {
            maior = numTres;
        }
        double menor = numUm;
        if (numDois<menor) {
        menor = numDois;
        }
        if (numTres<menor) {
        menor = numTres;
        }

        System.out.println(" Maior: " + maior);
        System.out.println(" Menor: " + menor);
        System.out.println(" Média: " + (numUm + numDois + numTres) / 3);

    sc.close();

    }
}