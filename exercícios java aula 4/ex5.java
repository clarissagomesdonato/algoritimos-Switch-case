//clarissa gomes donato
import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n1, n2;
        char opcao;

        System.out.print("Digite o primeiro número: ");
        n1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        n2 = sc.nextDouble();

        System.out.print("Escolha a opção (M/S/P/D): ");
        opcao = sc.next().toUpperCase().charAt(0);

        switch(opcao){
            case 'M':
                System.out.println("Média: " + (n1 + n2)/2);
                break;
            case 'S':
                System.out.println("Diferença: " + Math.abs(n1 - n2));
                break;
            case 'P':
                System.out.println("Produto: " + (n1 * n2));
                break;
            case 'D':
                if(n2 != 0)
                    System.out.println("Divisão: " + (n1 / n2));
                else
                    System.out.println("Não é possível dividir por zero!");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}