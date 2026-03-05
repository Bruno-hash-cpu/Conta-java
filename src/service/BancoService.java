package service;

import com.myproject.Conta;

public class BancoService {

    public void transferir(Conta origem, Conta destino, double valor) {
        origem.sacar(valor);
        destino.depositar(valor);
    }
}
