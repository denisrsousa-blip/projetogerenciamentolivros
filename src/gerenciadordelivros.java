import java.lang.reflect.Array;
import java.util.ArrayList;
public class gerenciadordelivros {

    ArrayList<String> Listalivros = new ArrayList<>();

    public void CadastrarLivro(String nomeLivro) {
      try {
          listalivros.add(nomeLivro);
          System.out.printf("O livro: %s foi cadastrado com sucesso!", nomeLivro);
      } catch (Exception e) {
          System.out.println("Erro ao cadastrar livro: " + error);
      }
    }


    public void ListarLivro() {}

    public void AtualizarLivro(int posicao, string novoNome) {
        if (posicao < 0|| posicao >= listalivros.size()){
            System.out.println("Indice e invalido");
            return;
        }
        String valorAntigo = listalivros.get(posicao);
        listalivros.set(posicao, novoNome);

        System.out.println("Livro `%s~ atualizado para `%s", valorAntigo, novoNome);

    }





    public void DeletarLivro() {}


}
