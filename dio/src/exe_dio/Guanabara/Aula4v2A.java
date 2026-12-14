package exe_dio.Guanabara;
//Se quero trabalhar com classe usando o método construtor
// Nesse aqui eu estarei utilizando o método construtor

public class Aula4v2A {
    //Classe "caneta"
    //atributos
    public String modelo;
    private float ponta;
    public  String cor;
    public boolean tampa;

    //método construtor
    public Aula4v2A(String m, float p, String c, boolean t){
        this.modelo = m;
        this.ponta = p;
        this.cor = c;
        this.tampa = t;
    }

    //métodos
    void status(){
        System.out.println("Caneta");
        System.out.println("Modelo: "+this.modelo);
        System.out.println("Ponta: "+this.ponta);
        System.out.println("Cor: "+this.cor);
        System.out.println("Está tampada? "+this.tampa);
    }
}
