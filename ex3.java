import java.util.Scanner;

public class ex3{

 public static void main(String[] args) {
    Scanner Leitor = new Scanner(System.in);
    System.out.println("Digite seu nome: ");
    String nome = Leitor.nextLine();
    System.out.println("Digite sua idade: ");
    int idade = Leitor.nextInt();
    System.out.println("Cadastro realizado com sucesso, " + nome + " " + idade);
 }

}
