//Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela
//Exercício comcluído com sucesso.
import java.util.Scanner;

public class exerc3 {
    
    public static void main(String[] args){
        System.out.println("Calculando a área de um retângulo.");
        System.out.print("Digite o valor de sua base:");
        var capture = new Scanner(System.in);
        var base = capture.nextInt();

        System.out.print("Digite o valor da altura:");
        var altura = capture.nextInt();
        
        var area = base * altura;

        System.out.printf("Retâmgulo:\n-Base:%d\n-Altura:%d\n-Área:%d",base, altura, area);

        capture.close();


    }
}
