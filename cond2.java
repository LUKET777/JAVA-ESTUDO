import java.util.Scanner;

public class cond2 {
    public static void main(String[] args) {
        Scanner Leitor = new Scanner (System.in);
        System.out.println("Digite um numero: ");
        int numero = Leitor.nextInt();
        if (numero % 2 == 0) {
            System.out.println("O numero é par");
        } 
        else {
            System.out.println("O numero é impar");

        }
    }
}
