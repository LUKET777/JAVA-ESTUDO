import java.util.Scanner;

public class lac4 {
    public static void main(String[] args) {
     Scanner Leitor = new Scanner(System.in);
     System.out.println("Digite um numero: ");
     int numero = Leitor.nextInt();

     int soma = 0;
     while (numero != 0) {
            soma += numero;
            System.out.println("Digite outro numero: ");
            numero = Leitor.nextInt();
     }
     System.out.println("A soma dos numeros digitados foi: " + soma);
    }
}
