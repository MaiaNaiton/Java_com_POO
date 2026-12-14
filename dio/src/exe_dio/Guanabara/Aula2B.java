//Exercício de criação de "class"
package exe_dio.Guanabara;
//Programa base, método principal/executável
public class Aula2B {
    public static void main(String[] args){
//Caneta 1:
        Aula2A c1 = new Aula2A();//chamando a classe

        c1.modelo = "java";
        c1.carga = 75;
        c1.cor = "Azul";
        c1.tampa();
        c1.ponta = 0.5f;
        c1.status();
        c1.rabiscar();
//Caneta 2:
        Aula2A c2 = new Aula2A();

        c2.modelo = "help-desk";
        c2.carga = 50;
        c2.cor = "Amarelo";
        c2.tampa();
        c2.ponta = 0.7f;
        c2.status();
        c2.rabiscar();

    }

}
