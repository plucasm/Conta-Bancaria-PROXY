package apresentacao;

import negocio.ContaBancaria;
import negocio.ContaBancariaReal;
import negocio.NivelAcesso;
import negocio.ProxySegurancaConta;

public class Main {
    public static void main(String[] args) {
        
        ContaBancaria contaPedro = new ContaBancariaReal(5000);
        ContaBancaria contaIgor = new ContaBancariaReal(10000);

        // TESTE 1: Usuário autorizado
        System.out.println("===== Teste 1: Usuário ADMIN =====");
        ContaBancaria proxyAdmin = new ProxySegurancaConta(contaPedro, NivelAcesso.ADMIN);

        //Acesso permitido
        proxyAdmin.depositar(150);
        proxyAdmin.sacar(200); // Protegido, mas permitido

        System.out.println("Saldo final: R$" + proxyAdmin.getSaldo());

        // TESTE 2: Usuário não autorizado
        System.out.println("===== Teste 2: Usuário CLIENTE =====");
        ContaBancaria proxyCliente = new ProxySegurancaConta(contaIgor, NivelAcesso.CLIENTE);

        proxyCliente.depositar(500);
        proxyCliente.sacar(200);

        System.out.println("Saldo final: R$" + proxyCliente.getSaldo());
    }
}
