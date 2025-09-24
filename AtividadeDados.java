import java.util.Scanner;

public class atividadedados{
  public static void main (String[] args) {

Scanner scanner = new Scanner(System.in);

System.out.println("Qual a sua idade?");
int idade = scanner.nextInt();
scanner.nextLine();

System.out.println("Qual o seu nome?");
String nome = scanner.nextLine();

System.out.println("Qual o seu cpf?");
String cpf = scanner.nextLine();

System.out.println(idade);
System.out.println(nome);
System.out.println(cpf);

scanner.close();
 }
}