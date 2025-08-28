import java.util.ArrayList;
public class Cliente extends Pessoa{

        private ArrayList<Venda>
historicoCompras;
        public Cliente (String nome, String cpf, Endereco endereco) {
            super(nome, cpf, endereco);
            
            this.historicoCompras = new ArrayList<>();
            
       }
        public void adicionarCompra (Venda venda) {
           historicoCompras.add (venda);
         }
        public void ListarCompra () {
            System.out.println("Historico de compras de"+getNome()+":");
            if(historicoCompras.isEmpty()){
                System.out.println("Nenhuma compra registrada");
            } else{
                for (Venda v : historicoCompras) {
                    System.out.println(v.exibirDetalhes());
                }
            }
        }
        public String exibirDetalhes(){
            return super.exibirDetalhes() + ", Numero de compras: "+historicoCompras.size();
        
        }
}
