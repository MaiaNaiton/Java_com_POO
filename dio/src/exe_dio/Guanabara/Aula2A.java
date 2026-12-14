//Exercício de criação de "class"
package exe_dio.Guanabara;

//As classes são usadas como modelos/formas de um objeto.
//Definição de classe/Configuração do objeto.

                // 5 atributos
public class Aula2A {
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;
                // 3 métodos
    void status(){
        System.out.print("__________________\n");
        System.out.println("Uma caneta");
        System.out.println("Modelo:"+ this.modelo);
        System.out.println("Cor:"+ this.cor);
        System.out.println("Carga:"+ this.carga);
        System.out.println("Ponta:"+ this.ponta);
        System.out.println("Está tampada?"+ this.tampada);
        System.out.print("___________________\n");
    }
    void tampa(){
        this.tampada = true;
    }
    void rabiscar(){
        if(this.tampada == true){
            System.out.println("Erro, a caneta está tampada!");
        }
        else{
            System.out.println("A caneta está rabiscando!");
        }
    }
}
