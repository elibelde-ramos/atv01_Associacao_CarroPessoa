public class Pessoa {
    private String nome;

    //Construtor de classe
    public Pessoa(String nome){
        this.nome = nome;

    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }
    public void usarCarro(Carro carro){
        System.out.println(this.nome + "Está usando carro: ");
        carro.dirigir();
    }

}
