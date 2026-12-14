import java.util.Scanner;

public class RascunhoBase { //Esse será um rascunho base para aprendisagem da sintax do java.
    public static void main(String[] args){
        System.out.println("Testando a saída de dados com JAVA!");
        //_______________________________________________________
        var algo = "olá";
        System.out.printf("%s\n",algo);
        //___________________________________captura de dados
        var capture = new Scanner(System.in); // iniciando a função de captura de dados.
        System.out.print("Digite algo:");
        var idade = capture.nextInt();
        System.out.print(idade);
        capture.close(); //Finalizando a função de captura de dados.

    }

}
