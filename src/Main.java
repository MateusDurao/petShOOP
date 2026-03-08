import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pet> listaPets = new ArrayList<>();


        int opcaoAcao = 0; //variavel da opção do menu
        while (opcaoAcao != 3) {
            System.out.println("==== Menu pet.shop ====\nO que deseja fazer?");
            System.out.println("(opção 1 - cadastrar pet)");
            System.out.println("(opção 2 - consultar lista de pets)");
            System.out.println("(opção 3 - sair)");

            opcaoAcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer

            switch (opcaoAcao) {

                case 1: //caso 1: cadastro de pet
                    System.out.println("ok você quer cadastrar um pet\nnome do pet:");
                    String nome = sc.nextLine();
                    System.out.println("informe a espécie:");
                    String especie = sc.nextLine();
                    System.out.println("informe a raca:");
                    String raca = sc.nextLine();
                    System.out.println("agora a idade:");
                    int idade= sc.nextInt();
                    Pet novoPet = new Pet(nome, especie, raca, idade); // cria objeto
                    listaPets.add(novoPet); //add na lista

                    System.out.println("Pet cadastrado com sucesso!");
                    break;

                case 2: //caso 2: consultar lista
                    int opcaoLista = 0; //variavel da opção da lista

                    if (listaPets.isEmpty()){
                        System.out.println("não há pets cadastrados!");
                    } else {
                        System.out.println("qual lista de pets você quer?\n1 - Cachorro || 2 - Gato || 3 - Todos");
                        opcaoLista = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoLista){

                            case 1: //caso for cachorro
                                for (Pet p : listaPets) {
                                    if (p.getEspecie().equalsIgnoreCase("Cachorro")){
                                        System.out.println("Nome: " + p.getNome() +
                                                "\nespécie: " + p.getEspecie() +
                                                "\nRaça: " + p.getRaca() +
                                                "\nIdade: " + p.getIdade());
                                        System.out.println("--------------------");
                                    }else {
                                        continue;
                                    }
                                }
                                break;
                            case 2: //caso for gato
                                for (Pet p : listaPets) {
                                    if (p.getEspecie().equalsIgnoreCase("Gato")){
                                        System.out.println("Nome: " + p.getNome() +
                                                "\nespécie: " + p.getEspecie() +
                                                "\nRaça: " + p.getRaca() +
                                                "\nIdade: " + p.getIdade());
                                        System.out.println("--------------------");
                                    }
                                }
                                break;
                            case 3: //printa todos os pets
                                System.out.println("aqui esta a lista dos pets cadastrados:\n--------------------");
                                    for (Pet p : listaPets) {
                                        System.out.println("Nome: " + p.getNome() +
                                                "\nespécie: " + p.getEspecie() +
                                                "\nRaça: " + p.getRaca() +
                                                "\nIdade: " + p.getIdade());
                                        System.out.println("--------------------");
                                    }
                                break;
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saindo...");
                    return;

                default:
                    System.out.println("Opção inválida!");
            }


        }
    }
}