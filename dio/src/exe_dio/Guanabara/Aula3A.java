//Exercício de criação de "class"
//Continuação da aula 2

package exe_dio.Guanabara;

//As classes são usadas como modelos/formas de um objeto.
//Definição de classe/Configuração do objeto.
                // 5 atributos
public class Aula3A {
    public String modelo;
    public String cor;
    private float ponta;
    protected int carga;
    protected boolean tampada;
                // 3 métodos
    public void status(){ // Informações que o terminal imprime
        System.out.print("=================\n");
        System.out.println("Uma caneta");
        System.out.println("Modelo:"+ this.modelo);
        System.out.println("Cor:"+ this.cor);
        System.out.println("Carga:"+ this.carga);
        System.out.println("Ponta:"+ this.ponta);
        System.out.println("Está tampada? "+ this.tampada);
        System.out.print("=================\n");
    }
    protected void tampada(){
        this.tampada = true;
    }
    protected void destampada(){
        this.tampada = false;
    }
    public void rabiscar(){
        if(this.tampada == true){
            System.out.println("Erro, a caneta está tampada!");
        }
        else{
            System.out.println("A caneta está rabiscando!");
        }
    }
}
