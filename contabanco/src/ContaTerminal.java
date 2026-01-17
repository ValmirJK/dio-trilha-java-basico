import java.util.Scanner;
import java.util.Locale;
public class ContaTerminal {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

 System.out.println("Digite o número da Agência!");
  scanner.next();

System.out.println("Digite o número da Conta!");
  int conta = scanner.nextInt();

 scanner.nextLine();

System.out.println("Digite o seu nome,por favor: ");
  String nomeCliente = scanner.nextLine();

System.out.println("Digite o seu saldo,por favor: ");
  double saldo = scanner.nextDouble();

System.out.println("Sua operação foi bem sucedida.\n "+nomeCliente+",Obrigado!");
  }
}

