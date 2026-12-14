//Estruturas de repetições 
import java.util.Scanner;

public class loop {

    public static void main(String[] args){
        var capture = new Scanner(System.in);
        var nome = "nio";
        while (!nome.equals("exit")) {
            System.out.print("Digite um nome:");
            nome = capture.next();
        }
        capture.close(); 
    }
}