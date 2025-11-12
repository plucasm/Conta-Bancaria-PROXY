package negocio;

public class ProxySegurancaConta implements ContaBancaria{

    private ContaBancaria contaBancaria;
    private NivelAcesso nivelAcesso;

    public ProxySegurancaConta(ContaBancaria conta, NivelAcesso nivelAcesso){
        if(conta == null) {
            throw new IllegalArgumentException("Conta não pode ser nula!");
        }
        this.contaBancaria = conta;
        this.nivelAcesso = nivelAcesso;
    }

    @Override
    public void depositar(double valor) {
        contaBancaria.depositar(valor);
    }

    @Override
    public void sacar(double valor) {
        System.out.println("\n----------TENTATIVA DE SAQUE----------\n");

        if(nivelAcesso.equals("ADMIN")){
            System.out.println("PROXY: Acesso concedido (Nível: ADMIN).\nExecutando saque....\n");
            contaBancaria.sacar(valor);
        } else {
            System.out.println("PROXY: Erro de segurança. Acesso negado para o nível " + nivelAcesso);
        }
    }

    @Override
    public double getSaldo() {
        return contaBancaria.getSaldo();
    }
    
}
