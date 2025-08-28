
public class Produto{
    private String nome;
    private double preco;
    private String tamanho;
    private int quantidadedeEstoque; 
    
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque){
        this.nome=nome;
        this.preco=preco;
        this.tamanho=tamanho;
        this.quantidadedeEstoque=quantidadedeEstoque;
        }
    public String getNome(){return nome;}
    public void setNome(String nome) {this.nome=nome;}
    public double getPreco (){return preco;}
    public void setPreco (double preco){this.preco=preco;}
    public String getTamanho () {return tamanho;}
    public void setTamanho (String tamanho) {this.tamanho=tamanho;}
    public int getquantidadedeEstoque () {return quantidadedeEstoque;}
    public void setquantidadedeEstoque (int quantidadedeEstoque) {this.quantidadedeEstoque=quantidadedeEstoque;}
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade<=this.quantidadedeEstoque){
        this.setquantidadedeEstoque(quantidadedeEstoque);
        return true;
        }
        return false;
    }  
    public void reporEstoque(int quantidade){
        if(quantidade>0){
            int novoEstoque = this.quantidadedeEstoque+quantidade;
            this.setquantidadedeEstoque(quantidadedeEstoque);
        }else{
            System.out.println("Erro: quantidade deve ser maior que zero.");
        }
    }
    public String exibirDetalhes(){
        return "Produto: "+nome+", Preco: R$"+String.format("%.2f", preco)+", Tamanho:"+tamanho+", Estoque: "+quantidadedeEstoque;
    }
}