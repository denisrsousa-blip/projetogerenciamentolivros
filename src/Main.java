import java.lang.reflect.Array;
import java.util.ArrayList;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    GerenciadorLivros gLivros = new GerenciadorLivros();
    boolean continuarRodando = true;

    do {
        System.out.println("Bem vindo ao sistema de gerenciamento de livros");
        System.out.println("[1] - Cadastrar livro");
        System.out.println("[2] - Listar Livro");
        System.out.println("[3] - Atualizar Livro");
        System.out.println("[4] - Deletar livro");
        System.out.println("[0] - Sair do programa");

        System.out.println("Informe uma op'c~ao do menu");
        int opcaoUsuario = sc.nextInt();

        switch (opcaoUsuario) {
            case 1:
                sc.nextLine();
                System.out.println("Bem vindo ao cadastro de livros");
                System.out.println("Informe o nome do livro");
                String nomeLivro = sc.nextline();

                gLivros.cadastrarLivro(nomeLivro);
                break;

        }

    } while (continuarRodando);



}


//public class Main {


   // public static void main(String[] args) {
      //  ArrayList<String> teste = new ArrayList<>();


      //  teste.add("Guilherme");
     //   teste.add("Fernanda");
       // teste.add("Diego");
      //  teste.add("Romulo");
       //  teste.add("Neymar");

       // System.out.println(teste.size());

     //   teste.remove("Neymar");

       // for (String nomes : teste) {
           // System.out.println(nomes);
      //  }

     //   System.out.println(teste.contains("Fernanda"));
 //   }




