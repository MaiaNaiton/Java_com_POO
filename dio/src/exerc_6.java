import java.util.Scanner;
import java.util.Locale;
//Exercício finalizado com sucesso.
/*Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu
IMC(IMC = peso/(altura * altura)) e seja exibida a mensagem de acordo com o resultado:

Se for menor ou igual a 18,5 "Abaixo do peso";
se for entre 18,6 e 24,9 "Peso ideal";
Se for entre 25,0 e 29,9 "Levemente acima do peso";
Se for entre 30,0 e 34,9 "Obesidade Grau I";
Se for entre 35,0 e 39,9 "Obesidade Grau II (Severa)";
Se for maior ou igual a 40,0 "Obesidade III (Mórbida)"; */

public class exerc_6 {
    public static void main(String[] args){
        var capture = new Scanner(System.in).useLocale(Locale.US);//Configuração pafa fazer o scanner aceitar "." invez de "," nos input.

//Entrada de dados
        System.out.print("Digite sua altura:");
        var altura = capture.nextFloat();
        System.out.print("Digite seu peso:");
        var peso = capture.nextFloat();

        
//Processamento de dados
        var imc = peso / (altura * altura);

//Saída de dados
        if (altura > 0 && peso > 0){
            if(imc <= 18.5){
                System.out.printf("Imc = %.2f Abaixo do peso", imc);
            }
            else if (imc <= 24.9){
                System.out.printf("Imc = %.2f Peso ideal", imc);
            }
            else if(imc <= 29.9){
                System.out.printf("Imc = %.2f Levemente acima do peso", imc);
            }
            else if(imc <= 34.9){
                System.out.printf("Imc = %.2f Obesidade grau I", imc);
            }
            else if(imc <= 39.9){
                System.out.printf("Imc = %.2f Obesidade grau II (Severa)", imc);
            }
            else {
                System.out.printf("Imc = %.2f Obesidade grau III (Mórbida)", imc);
            }
        }
        else{
            System.out.println("Opção inválida, tente novamente.");
        }
        capture.close();
    }
    
}
