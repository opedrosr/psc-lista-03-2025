import java.util.Scanner;

public class Qdois {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorPago = 0;
        double valorCompra = 0;
        double troco = 0;
        int[] notas = {50, 20, 10, 5, 2, 1}; 

        System.out.println("Máquina de vendas automática!");

        System.out.print("Digite o valor da sua compra: ");
        valorCompra = sc.nextDouble();

        System.out.print("Digite o valor pago: ");
        valorPago = sc.nextDouble();

        if (valorPago < valorCompra) {
            System.out.println("O valor pago é insuficiente!");
        } else {
            troco = valorPago - valorCompra;
            System.out.printf("Sua compra foi concluída com sucesso. Troco a ser devolvido: R$ %.2f%", troco);

            int trocoCentavos = (int)(troco * 100);

            System.out.println("Notas a serem devolvidas:");
            for (int nota:notas) {
                int notaCentavos = nota * 100;
                int quantidadeNotas = trocoCentavos / notaCentavos;
            if (quantidadeNotas > 0) {
                    System.out.println("Notas de R$ " + nota + ": " + quantidadeNotas);
                    trocoCentavos %= notaCentavos;
                }
            }
        }

        sc.close();
    }
}
