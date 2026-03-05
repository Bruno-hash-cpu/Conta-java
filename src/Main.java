import src.main.java.com.mycompany.app.*;
import service.BancoService;

public class Main {

    public static void main(String[] args) {

        // chamada do objeto
        Cliente cliente1 = new Cliente("Bruno", "123");
        Cliente cliente2 = new Cliente("Maria", "456");

        Conta cc = new ContaCorrente("001", cliente1);
        Conta cp = new ContaPoupanca("002", cliente2);

        cc.depositar(1000);
        cc.sacar(200);

        BancoService banco = new BancoService();
        banco.transferir(cc, cp, 300);

        System.out.println("Saldo CC: " + cc.getSaldo());
        System.out.println("Saldo CP: " + cp.getSaldo());
    }
}
