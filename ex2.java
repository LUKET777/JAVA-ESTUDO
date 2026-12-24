import java.util.Scanner;

 public class ex2 {
   
    public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in);
        System.out.println("Digite o primeiro numero:");
        int num1 = leitor.nextInt();
        System.out.println("Digite o segundo numero:");
        int num2 = leitor.nextInt();
        int soma = num1 + num2;
        System.out.println("A soma dos numeros é: " + soma);
        int num3 = num1 * num2;
        System.out.println("A multiplicação dos numeros é: " + num3);
    }

 }