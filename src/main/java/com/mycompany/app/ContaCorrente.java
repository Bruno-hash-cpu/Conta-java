package src.main.java.com.mycompany.app;

public class ContaCorrente extends Conta {

    public ContaCorrente(String numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public void aplicarTaxa() {
        saldo -= 10.0; // taxa fixa mensal
    }
}
