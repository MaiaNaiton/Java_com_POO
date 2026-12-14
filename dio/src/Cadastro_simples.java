import java.util.Scanner;

public class Cadastro_simples { //Validação simples

    public static void main(String[] args){
        var scanner = new Scanner(System.in);          //Abre um canal de comunicação com o sistema para escutar o teclado, é como o "scanf" da linguagem C.
        System.out.println("Quantos anos vc tem?"); //Saida de dados, imprime na tela.
        var idade = scanner.nextInt();                //Declaranção de variável .
        System.out.println("Você é emancipado?");
        var emancipatodo = scanner.nextBoolean();
        //Regra de negócio 
        //Comparando variáveis ára fazer uma validação true, false.
        var vcPodeDirigir = idade >= 18 || (emancipatodo && idade == 16); //Condição simples de validação.
        System.out.printf("Você pode dirigir? (%s) \n", vcPodeDirigir); //Imprime o resultado na tela.

        scanner.close(); //Fecha o canal de comunicação do "System.in".
    }
}