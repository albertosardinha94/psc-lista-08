import java.util.Scanner;

public class CalculaImposto {

    
    public static double somaImposto(double taxaImposto, double custo) {
        return custo + (custo * taxaImposto / 100);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o custo do item (antes do imposto): ");
        double custo = scanner.nextDouble();

        System.out.print("Digite a taxa de imposto (em %): ");
        double taxa = scanner.nextDouble();

        double custoComImposto = somaImposto(taxa, custo);

        System.out.printf("O custo do item com imposto é: R$ %.2f%n", custoComImposto);

        scanner.close();
    }
}

