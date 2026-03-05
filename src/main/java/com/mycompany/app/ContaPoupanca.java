package src.main.java.com.mycompany.app;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public void aplicarTaxa() {
        saldo *= 1.02; // rendimento de 2%
    }
}
