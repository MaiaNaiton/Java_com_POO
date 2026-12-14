//Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
//Exercício concluído.
import java.util.Scanner;

public class exerc4 {
    public static void main(String[] args){
        var capture = new Scanner(System.in);
//Entrada de ados do primeiro candidato
        System.out.print("Cadidado 1 Nome:");
        var nomeC1 = capture.next();
        System.out.print("Candidato 1 Idade:");
        var idadeC1 = capture.nextInt();
//Entrada de dados do segundo candidato
        System.out.print("Candidato 2 Nome:");
        var nomeC2 = capture.next();
        System.out.print("Candidato 2 Idade:");
        var idadeC2 = capture.nextInt();
//Processamento de dados
        var diferente = Math.abs(idadeC1 - idadeC2);
//Saída de dados dos clientes
        System.out.printf("Processamento...\nCandidado 1 %s\nIdade: %d\nCandidato 2 %s\nIdade: %d\nDiferenças de idade %d anos",nomeC1,idadeC1,nomeC2,idadeC2,diferente);

        capture.close();
    } 
}
