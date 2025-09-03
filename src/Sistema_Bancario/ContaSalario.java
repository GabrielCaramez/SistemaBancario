package Sistema_Bancario;

public class ContaSalario extends Conta {
    private String empresaConveniada;

    public ContaSalario(String numero, String titular, double saldo, String agencia, String empresaConveniada) {
        super(numero, titular, saldo, agencia);
        this.empresaConveniada = empresaConveniada;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 1000.0) {
            super.sacar(valor);
        } else {
            System.out.println("Saque não permitido. Limite de R$ 1000,00.");
        }
    }

    @Override
    public double calcularSaldoFinal() {
        return getSaldo();  // Sem alterações
    }
}
