//Exercício finalizado.
import java.util.Scanner;
import java.time.OffsetDateTime; //Para trabalhar com datas dentro do programa.

public class exerc1 {// Exercicio um do bootcamp = capturar nome e idade:Olá "string" você tem "int" anos.
    public static void main(String[] args){
//___________________________________________1° etapa: capturar o nome.
        System.out.print("Digite seu nome:");
        var capture = new Scanner(System.in); //Função de captura de dados declarada.
        var nome = capture.next();
//___________________________________________2° etapa: capturar ano de nascimento para obter idade.
        var ano = OffsetDateTime.now().getYear();
        System.out.print("Digite seu ano de nascimento:");
        var nasc = capture.nextInt();
        var idade = ano - nasc;
//__________________________________________3° etapa: imprimir na tela.
        System.out.printf("Olá, %s atualmente vc tem %d anos de idadde.", nome, idade);

        capture.close();
    }
}
