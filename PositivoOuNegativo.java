

import java.util.Scanner;

public class PositivoOuNegativo {

   
    public static char verificaNumero(int num) {
        if (num > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        char resultado = verificaNumero(numero);

        System.out.println("O resultado é: " + resultado);

        scanner.close();
    }
}
