// if, else
import java.util.Scanner;

public class Condicionais {
    public static void main(String[] args){
        var capture = new Scanner(System.in);
        System.out.print("Digite sua idade:");
        var idade = capture.nextInt();

        if (idade <= 0){
            System.out.println("Valor inválido, tente novamente.");
        }
        else if (idade <= 17){
            System.out.println("Sujeitinho menor de idade");
        }
        else if (idade <= 59){
            System.out.println("Faze adulta");
        }
        else{
            System.out.println("Terceirona");
        }

        capture.close();
    }
}
