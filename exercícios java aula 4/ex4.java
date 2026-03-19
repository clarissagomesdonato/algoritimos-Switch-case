//clarissa gomes donato
import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char plano;
        double salario, novoSalario;

        System.out.print("Digite o plano (A/B/C): ");
        plano = sc.next().toUpperCase().charAt(0);

        System.out.print("Digite o salário atual: ");
        salario = sc.nextDouble();

        switch(plano){
            case 'A': novoSalario = salario * 1.10; break;
            case 'B': novoSalario = salario * 1.15; break;
            case 'C': novoSalario = salario * 1.20; break;
            default:
                System.out.println("Plano inválido!");
                return;
        }

        System.out.println("Novo salário: R$ " + novoSalario);
    }
}