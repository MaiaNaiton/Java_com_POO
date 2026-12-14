package exe_dio.Desafio06;
/* Projeto concluido.
Representa um carro com controle de ignição, 6 marchas,
velocidade máxima de 120km/h e controle de direção.
*/
public class Carro {

    private boolean chave = false; // false = desligado, true = ligado.
    public int marcha = 0; // Posição da marcha de 0 a 6°
    public float velocimetro = 0; // velocidade de 0 a 120km/h

    void ligar(){
        chave = true;
        System.out.println("Ignição");
    }
    /*
    Acrescenta marcha (até 6) dês de que o carro esteja ligado e atinja os limites de cada marcha. */
    void upMarcha(){
        if (chave != false && marcha < 6 && velocimetro == marcha *20){
            marcha ++;
            System.out.println("Marcha: "+this.marcha);
                if (marcha == 1){
                    System.out.println("Engatado");
                }
        }
    }

    void acelerar(){
        if (chave != false && marcha > 0 && velocimetro < marcha * 20){
            velocimetro++;
            System.out.println("Velocidade: "+this.velocimetro+" km");
            if (velocimetro <= 1){
                System.out.println("Veículo em movimento");
            }
        }
    }
//Controle de direção, Esquerda ou direita, des de que seja respeitado a velocidade de 40km/h.
    void virarEsquerda(){
        if (chave != false && velocimetro >= 1 && velocimetro <= 40){
            System.out.println("\nConverção a esquerda");
        }
        else{
            System.out.println("Velocidade acima do permitido");
        }
    }
    void virarDireita(){
        if (chave != false && velocimetro >= 1 && velocimetro <=40){
            System.out.println("\nConverção a direita");
        }else{
            System.out.println("Velocidade acima do permitido");
        }
    }
    void dimunuirVelocidade(){
        if(chave != false && marcha > 0 && velocimetro > 0){
            velocimetro--;
            System.out.println("Veículo em movimento velocidade:" +this.velocimetro+" km");
        }
    }
    void downMarcha(){
        if (chave != false && marcha > 0 && velocimetro <= (marcha -1) *20){
            marcha --;
            System.out.println("Redução de marcha\n marcha: "+this.marcha);
        }
    }
    void desligar(){
        if (velocimetro == 0 && marcha == 0){
            chave = false;
            System.out.println("Carro desligado");
        }
    }

    void status(){
        System.out.println("\n");
        System.out.println("Posição da marcha: "+this.marcha);
        System.out.println("Velocidade: "+this.velocimetro);
    }


}
