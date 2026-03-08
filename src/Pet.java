public class Pet {
    public String nome;
    public String especie;
    public String raca;
    public int idade;

    public Pet( String nome, String especie, String raca, int idade){
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;

    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

}
