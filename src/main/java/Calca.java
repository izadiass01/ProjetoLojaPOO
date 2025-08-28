public class Calca extends Produto {

public Calca(String nome, double preco, String tamanho, int quantEstoque) {
super(nome, preco, tamanho, quantEstoque, quantEstoque);
}
public String exibirDetalhes(){
return "calça - "+super.exibirDetalhes();
}

}

