//Escreva um código que receba o tamanho do lado de um quadrado, 
//calcule sua área e exiba na tela fórmula: área=lado X lado
//Exercicio 2 concluído.
import java.util.Scanner;

public class exerc2 {
    public static void main(String[] args){
        System.out.print("Digite o tamanho do lado de um quadrado:");

        var capture = new Scanner(System.in);
        var lado = capture.nextInt();
        var area = lado * lado; //Aplicação da fórmula do quadrado.

        System.out.printf("Você escolheu %d, sua área possui %d m².", lado, area);

        capture.close();
    }
}
