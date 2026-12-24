import java.util.Scanner;

public class ex1 {

 public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    System.out.println("Digite sua idade: ");
    int idade = leitor.nextInt() + 10;
    System.out.println("Sua idade daqui a 10 anos será: " + idade);
 }

}
