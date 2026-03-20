import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        Usuario usuario = new Usuario(nome);

        int opcao;

        do {
            System.out.println("\n1 - Adicionar entrada");
            System.out.println("2 - Adicionar saída");
            System.out.println("3 - Ver saldo");
            System.out.println("4 - Listar transações");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1 || opcao == 2) {
                System.out.print("Valor: ");
                double valor = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Descrição: ");
                String desc = scanner.nextLine();

                String tipo = (opcao == 1) ? "entrada" : "saida";

                usuario.adicionarTransacao(new Transacao(tipo, valor, desc));
            }

            if (opcao == 3) {
                System.out.println("Saldo: R$ " + usuario.calcularSaldo());
            }

            if (opcao == 4) {
                usuario.listarTransacoes();
            }

        } while (opcao != 0);

        System.out.println("Encerrado.");
    }
}