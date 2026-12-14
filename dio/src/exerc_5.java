//Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
//Exercício concluído.
import java.util.Scanner;

public class exerc_5 {
    public static void main(String[] args){
        var capture = new Scanner(System.in);
        System.out.print("Digite um número:");
        var num = capture.nextInt();
//                                         Tabuada de um número aleatorio
        for(var contador = 1;contador <= 10;contador++){
            var resultado = num * contador;
            System.out.printf(" %d x %d = %d \n",num, contador, resultado);
        }
        capture.close();
    }
}
