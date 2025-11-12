package negocio;

public class ContaBancariaReal implements ContaBancaria{

    private double saldo;

    public ContaBancariaReal(double saldoInicial){
        this.saldo = saldoInicial;
    }

    @Override
    public void depositar(double valor) {
        this.saldo +=valor;
        System.out.println("Depósito de R$" + valor+ "realizado.\nSaldo atual: R$" + saldo);
    }

    @Override
    public void sacar(double valor) {
        if(saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado.\nSaldo atual: R$" + saldo);
        } else {
            System.out.println("[ERRO]: Saldo insuficiente para saque!\n");
        }
    }

    @Override
    public double getSaldo() {
        return this.saldo;
    }
    
}
