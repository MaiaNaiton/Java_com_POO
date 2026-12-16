package guanabara;
/*
Ultra emoji combat
    perfil do lutador: */

public class Aula7A_UEC_classe_lutador {  
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String categoria;
    private int vitorias;
    private int derrotas;
    private int empates;

    public String getNome(){
        return nome;
    }
    public void setNome(String no){
        this.nome = no;
    }
    public String getNacionalidade(){
        return nacionalidade;
    }
    public void setNacionalidade(String nc){
        this.nacionalidade = nc;
    }
    public int getIdade(){
        return idade;
    }
    public void setIdade(int id){
        this.idade = id;
    }
    public float getAltura(){
        return altura;
    }
    public void setAltura(float alt){
        this.altura = alt;
    }
    public float getPeso(){
        return peso;
    }
    public void setPeso(float ps){
        this.peso = ps;
        setCategoria();
    }
    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(){
        if(this.peso < 52){
            categoria = "Inválida";
        }
        else if(this.peso <= 70.3){
            categoria = "leve";
        }
        else if(this.peso <= 83.9){
            categoria = "Medio ligeiro";
        }
        else{
            categoria = "Pesado";
        }
    }
    public int getVitorias(){
        return vitorias;
    }
    public void setVitorias(int vit){
        this.vitorias = vit;
    }
    public int getDerrotas(){
        return derrotas;
    }
    public void setDerrotas(int der){
        this.derrotas = der;
    }
    public int getEmpates(){
        return empates;
    }
    public void setEmpates(int emp){
        this.empates = emp;
    }
}
