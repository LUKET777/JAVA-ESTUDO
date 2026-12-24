import java.util.Scanner;

public class condicionais {
    public static void main(String[] args) {
     Scanner leitor = new Scanner(System.in);
     System.out.println("Digite sua idade: ");
     int idade = leitor.nextInt();
     boolean temcarteira = false;

    if (idade <= 12) {
        System.out.println("Você é uma criança.");
    } 
    else if (idade < 18) {
        System.out.println("Você é um adolescente.");
    }
    
    else {
        System.out.println("Você é um adulto.");
    }

    if (idade >= 18 && temcarteira) {
        System.out.println("Você pode dirigir.");
    } 
    else {
        System.out.println("Você não pode dirigir.");
    }
    }
}