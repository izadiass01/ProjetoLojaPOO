import java.time.LocalDateTime;

    public class Venda {
    private Cliente cliente;
    private Funcionario funcionario;
    private LocalDateTime data;
    private double totaL;

    public Venda(Cliente clientye, Funcionario funcionario){
        this.cliente=cliente;
        this.funcionario=funcionario;
        this.data=LocalDateTime.now();
        this.totaL=0.0;
    }
public double getTotal() {
    return this.totaL;
    }
public Cliente getCliente() {
    return this.cliente;
    }
public Funcionario getFuncionario() {
    return this.funcionario;
    }

    public String exibirDetalhes(){
        return "incompleto";
    }
    }