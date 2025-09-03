package Sistema_Bancario;

public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

    public ContaCorrente(String numero, String titular, double saldo, String agencia, double limiteChequeEspecial) {
        super(numero, titular, saldo, agencia);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public double calcularSaldoFinal() {
        return getSaldo() - 15.0;
    }
}

