package guanabara;

public class Aula6C_Classe implements Aula6B_Interface{

    //Atributos
    private int volume;
    private boolean ligado;
    private boolean tocando;

    //Metodos especiais
    public Aula6C_Classe(){ //Método Construtor
        this.volume = 50;
        this.ligado = false;
        this.tocando = false;
    }

    public int getVolume(){
        return volume;
    }
    public void setVolume(int volume){
        this.volume = volume;
    }
    public boolean getLigado(){
        return ligado;
    }
    public void setLigado(boolean ligado){
        this.ligado = ligado;
    }
    public boolean getTocando(){
        return tocando;
    }
    public void setTocando(boolean tocando){
        this.tocando = tocando;
    }
//_______________________________________________________________________
    @Override
    public void ligar() {
        this.setLigado(true);
    }

    @Override
    public void desligar() {
        this.setLigado(false);
        
    }

    @Override
    public void abrirMenu() {
        if(this.getLigado()){
            System.out.println("Está ligado? "+this.getLigado());
            System.out.println("Volume "+this.getVolume());
            for(var i = 0; i <= this.getVolume(); i += 10){
                System.out.print("|");
            }
        }
    }

    @Override
    public void fecharMenu() {
        if(this.getLigado()){
            System.out.println("Fechando menu...");
        }
    }

    @Override
    public void maisVol() {
        if(this.getLigado()){
            this.setVolume(this.getVolume() + 5);
        }
    }

    @Override
    public void menosvol() {
        if(this.getLigado()){
            this.setVolume(this.getVolume() - 5);
        }
    }

    @Override
    public void ativarMudo() {
        if(this.getLigado() && this.getVolume() > 0){
            this.setVolume(0);
        }
        
    }

    @Override
    public void desativarMudo() {
        if(this.getLigado() && this.getVolume() == 0){
            this.setVolume(50);
        }
        
    }

    @Override
    public void play() {
        if(this.getLigado() && !this.getTocando()){
            this.setTocando(true);
        }
    }

    @Override
    public void pause() {
        if(this.getLigado() && this.getTocando()){
            this.setTocando(false);
        }
    }

}
