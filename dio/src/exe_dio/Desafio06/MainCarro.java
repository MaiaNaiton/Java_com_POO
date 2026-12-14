package exe_dio.Desafio06;
/*
Simula os comandos de um carro
*/
public class MainCarro {
    public static void main(String[] args){
        Carro c1 = new Carro();

        c1.ligar();
        c1.upMarcha();

        for(var c = 0; c < 20; c++){
            c1.acelerar();
        }

        c1.upMarcha();

        for(var c = 0; c < 20; c++){
            c1.acelerar();
        }

        c1.upMarcha();

        c1.virarDireita();

        for(var c = 0; c < 20; c++){
            c1.acelerar();
        }
        c1.upMarcha();

        for(var c = 20; c > 0; c--){
            c1.dimunuirVelocidade();
        }
        c1.downMarcha();

        c1.virarEsquerda();

        for(var c = 20; c > 0; c--){
            c1.dimunuirVelocidade();
        }
        c1.downMarcha();
        
        for(var c = 20; c > 0; c--){
            c1.dimunuirVelocidade();
        }

        c1.downMarcha();

        for(var c = 20; c > 0; c--){
            c1.dimunuirVelocidade();
        }
        c1.downMarcha();
        c1.downMarcha();
        c1.desligar();
    }
}
