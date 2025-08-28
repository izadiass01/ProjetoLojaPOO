public class Camiseta extends Produto{

public Camiseta(String nome, double preco, String tamanho, int quantEstoque) {
super(nome, preco, tamanho, quantEstoque, quantEstoque);
}
public String exibirDetalhes(){
return "camiseta- "+super.exibirDetalhes();
}
}