package exe_dio.Guanabara;

//Classe do programa
public class Aula4A {
//atributos
    public String modelo;
    public boolean tampada;

    private  float ponta;
    private String cor;


//métodos

                            // do atrubuto "modelo"
/*
    public String getModelo(){   //get = pegar, funciona como uma porta de saída
        return this.modelo;
    }
    public void setModelo(String m){  //set = modificar, funciona como uma porta de entrada seguro.
        this.modelo = m;
    } */
                            //do atributo "ponta"
    public float getPonta(){  //método getters
        return this.ponta;
    }
    public void setPonta(float p){ //método setters
        this.ponta = p;
    }
                        //do atributo "Cor"
    public String getCor(){
        return this.cor;
    }
    public void setCor(String c){
        this.cor = c;
    }

    //Método para imprimir na tela
    public void status(){
        System.out.println("Uma caneta");
        System.out.println("Modelo da caneta:"+ this.modelo);
        System.out.println("Ponta da caneta:"+ this.ponta);
        System.out.println("Cor:"+ this.cor);
        System.out.println("Está: "+ this.tampada);
    }
}