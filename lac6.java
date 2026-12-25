import java.util.Scanner;

public class lac6 {
    public static void main(String[] args) {
        Scanner Leitor = new Scanner (System.in);
        int numero = 0;
        do {
            System.out.println("Digite um numero: ");
            numero = Leitor.nextInt();
        } while (numero <= 0);
        System.out.println("O numero digitado foi: " + numero);


    }
}
