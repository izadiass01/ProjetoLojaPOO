import java.util.ArrayList;

public class Estoque {

//ATRIBUTOS
private ArrayList estoqueCamiseta;
private ArrayList estoqueCalca;

//CONSTRUTOR
public Estoque() {
this.estoqueCamiseta = new ArrayList<>();
this.estoqueCalca = new ArrayList<>();
}

//METODO ADICIONAR TIPOS DE CAMISA
public void adicionarCamiseta(Camiseta c) {
estoqueCamiseta.add(c);
System.out.println("Camiseta - " + c.getNome() + "adicionada ao estoque.");
}

//METODO BUSCAR POR NOME - CAMISAS
public Camiseta buscarCamiseta(String nome) {
for (Camiseta c : estoqueCamiseta) {
if (c.getNome().equalsIgnoreCase(nome)) {
return c;
}
}
return null;
}

//VER ESTOQUE - CAMISAS
public void verEstoqueCamiseta() {
System.out.println("--- Estoque camisetas ---");
if (estoqueCamiseta.isEmpty()) {
System.out.println("Nenhuma camisa no estoque.");
} else {
for (Camiseta c : estoqueCamiseta) {
System.out.println(c.exibirDetalhes());
}
}
}

//REPOR ESTOQUE - CAMISAS
public void reporEstoqueCamiseta(String nome, int quantidade) {
Camiseta c = buscarCamisa(nome);
if (c != null) {
c.reporEstoque(quantidade);
} else {
System.out.println("Camisa não encontrada...");
}

}

//METODO ADICIONAR CALÇA
public void adicionarCalca(Calca e) {
estoqueCalca.add(e);
System.out.println("Calça - " + e.getNome() + "adicionada ao estoque.");
}

//METODO BUSCAR CALÇA
public Calca buscarCalca(String nome) {
for (Calca e : estoqueCalca) {
if (e.getNome().equalsIgnoreCase(nome)) {
return e;
}
}
return null;
}

//METODO CONSULTAR CALÇA
public void verEstoqueCalca() {
System.out.println("--- Estoque calças ---");
if (estoqueCalca.isEmpty()) {
System.out.println("Nenhuma calça no estoque.");
} else {
for (Calca e : estoqueCalca) {
System.out.println(e.exibirDetalhes());
}
}
}

//METODO REPOR ESTOQUE CALÇA
public void reporEstoqueCalca(String nome, int quantidade) {
Calca e = buscarCalca(nome);
if (e != null) {
e.reporEstoque(quantidade);
} else {
System.out.println("Calca não encontrada...");
}

}
}