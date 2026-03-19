//clarissa gomes donato
import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int codigo, quantidade;
        double preco = 0;

        System.out.print("Digite o código do produto: ");
        codigo = sc.nextInt();

        System.out.print("Digite a quantidade: ");
        quantidade = sc.nextInt();

        switch(codigo){
            case 100: preco = 1.20; break;
            case 101: preco = 1.30; break;
            case 102: preco = 1.50; break;
            case 103: preco = 1.20; break;
            case 104: preco = 1.30; break;
            case 105: preco = 1.00; break;
            default:
                System.out.println("Código inválido!");
                return;
        }

        double total = preco * quantidade;

        System.out.println("Total a pagar: R$ " + total);
    }
}