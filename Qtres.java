import java.util.Scanner;

public class Qtres {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vamos resolver uma equação do tipo: ax² + bx + c = 0");

        
        System.out.print("Digite o valor de a: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor de b: ");
        double b = scanner.nextDouble();

        System.out.print("Digite o valor de c: ");
        double c = scanner.nextDouble();

        if (a == 0 && b == 0 && c != 0) {
            System.out.println("\nCoeficientes informados incorretamente. A equação não tem solução.");
        }
        
        else if (a == 0) {
            System.out.println("\nEsta é uma equação de primeiro grau.");
            double raiz = -c / b;
            System.out.println("A raiz da equação é: " + raiz);
        }else {
         
        double delta = (b * b) - 4 * a * c;
        System.out.println("\nO valor do delta é: " + delta);

            if (delta < 0) {
                System.out.println("Esta equação não possui raízes reais.");
            }
           
            else if (delta == 0) {
                System.out.println("Esta equação possui duas raízes reais iguais.");
                
                double raiz = -b / (2 * a);
                System.out.println("A raiz da equação é: " + raiz);
            }
            
            else { // delta > 0
                System.out.println("Esta equação possui duas raízes reais diferentes.");
               
                double raiz1 = (-b + Math.sqrt(delta)) / (2 * a);
                double raiz2 = (-b - Math.sqrt(delta)) / (2 * a);
                
                System.out.println("A primeira raiz (x1) é: " + raiz1);
                System.out.println("A segunda raiz (x2) é: " + raiz2);
            }
        }
     
        scanner.close();
    }
}