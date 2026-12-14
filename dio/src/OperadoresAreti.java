import java.util.Scanner;

public class OperadoresAreti {
    public static void main(String[] argd){
        var scanner = new Scanner(System.in);  //Abre a entrada de dados
        System.out.println("Digie qual quer número inteiro:");
        var num = scanner.nextInt();
        System.out.println(num);

        scanner.close();    // Fecha a entrada de dados

    }
    
}
