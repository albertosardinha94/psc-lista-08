import java.util.Scanner;

public class ConversaoHora {

    
    public static int converteHora(int hora24, char[] periodo) {
        if (hora24 == 0) {
            periodo[0] = 'A';
            return 12;
        } else if (hora24 == 12) {
            periodo[0] = 'P';
            return 12;
        } else if (hora24 > 12) {
            periodo[0] = 'P';
            return hora24 - 12;
        } else {
            periodo[0] = 'A';
            return hora24; 
        }
    }

    
    public static void mostraHora(int hora12, int minuto, char periodo) {
        String sufixo = (periodo == 'A') ? "A.M." : "P.M.";
        System.out.printf("Hora convertida: %d:%02d %s%n", hora12, minuto, sufixo);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char opcao;

        do {
            System.out.print("Digite a hora (0–23): ");
            int hora = scanner.nextInt();

            System.out.print("Digite os minutos (0–59): ");
            int minuto = scanner.nextInt();

           
            char[] periodo = new char[1];

            
            int hora12 = converteHora(hora, periodo);

            
            mostraHora(hora12, minuto, periodo[0]);

            System.out.print("Deseja converter outro horário? (S/N): ");
            opcao = scanner.next().toUpperCase().charAt(0);

        } while (opcao == 'S');

        System.out.println("Programa encerrado!");
        scanner.close();
    }
}


