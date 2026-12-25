import java.util.Scanner;

public class cond4 {
    public static void main(String[] args) {
        Scanner Leitor = new Scanner (System.in);
        System.out.println("Digite idade: ");
        int idade = Leitor.nextInt();
        if (idade >= 18) {
            System.out.println( "Maior de idade");
        } else {
            System.out.println(18 - idade + " anos para ser maior de idade");
        }
    }
}

