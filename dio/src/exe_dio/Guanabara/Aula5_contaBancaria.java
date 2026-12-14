//Classe da conta bancária
package exe_dio.Guanabara;
import java.util.Scanner;


public class Aula5_contaBancaria {
    private Scanner capture = new Scanner(System.in);

    //atributos: Defininado caracteristicas da conta.  (5 atributos)
    public int numConta;
    protected  String tipoConta;
    public String dono;

    private static  final double TAXA_MENSAL = 20;
    private  boolean taxaStatus;
    private boolean statusC;
    private double saldo = 100;


    //Liberando leitura e modificação para a classe main do programa.
    public boolean getStatus(){
        return this.statusC;
    }
    /* 
    public void setStatus(boolean st){
        this.statusC = st;
    }*/
    public double getSaldo(){
        return this.saldo;
    }

    /*
    public void setSaldo(double sal){
        this.saldo = sal;
    }
    */

    //definindo funções da conta. (5 métodos)
    public void aberturaConta(){           //Métudo usado para registrar uma conta.

        System.out.print("Nome do dono: ");
        this.dono = capture.next();
        System.out.print("Tipo de conta: ");
        this.tipoConta = capture.next();
        statusC = true;
        numConta = 1;
        saldo = 00;
        taxaStatus = true;

    }

    /*Para q haja diferenciação entre o atrubuto e o método:
        atrubuto = statusC
        método = status
     */
    void status(){  
        System.out.println("\nConta n°: "+this.numConta);
        System.out.println("Nome: "+this.dono);

        if(!tipoConta.equalsIgnoreCase("CP") && !tipoConta.equalsIgnoreCase("CC")){
        System.out.println("Escolha:\nCP = conta polpança\nCC = conta corrente");
    }
        else if(tipoConta.equalsIgnoreCase("CP")){
            tipoConta = "CP";
            saldo += 150;
            System.out.println("Conta polpança");
        }
        else{
            System.out.println("Conta corrente");
            tipoConta = "CC";
            saldo += 50;
            }
            
        System.out.println("Saldo: "+this.saldo);
    }


    public void deposito(){

        if (this.statusC && taxaStatus != false)// Mesmo que statusC == true
            {
            System.out.print("\nValor do deposito R$: ");
            this.saldo += capture.nextDouble();
        }
        else{
            System.out.println("\nConta inválida");
        }
    }

    public void sacar(){
        if (this.statusC && saldo > 0 && taxaStatus != false){
            System.out.print("\nValor a sacar R$: ");
            this.saldo -= capture.nextDouble();
        }
        else{
            System.out.println("\nConta inválida!");
        }
    }

    public void mensalidade(){
        System.out.print("\nPagar mensalidade[y/n]: ");
        var pago = capture.next();
        if(pago.equalsIgnoreCase("y")){
            taxaStatus = true;
            this.saldo -= TAXA_MENSAL;
            System.out.println("Taxa mensal paga com sucesso");
        }
        else if(pago.equalsIgnoreCase("n")){
            taxaStatus = false;
            System.out.println("Taxa mensal pendente");
        }
        else{
            System.out.println("Opção inválida!");
        }

    }

    void fecharConta(){
        if(saldo != 0){
            System.out.println("\nEfeturar a retirada dos valoes em conta para fechamento da mesma.");
        }
        else{
            statusC = false;
        }
    }

}
