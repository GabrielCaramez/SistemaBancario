package Sistema_Bancario;

public class Main {
    public static void main(String[] args) {
        Conta conta1 = new ContaCorrente("123", "João", 1000.0, "001", 500.0);
        Conta conta2 = new ContaPoupanca("456", "Maria", 1500.0, "002", 10);
        Conta conta3 = new ContaSalario("789", "Carlos", 800.0, "003", "EmpresaX");

        // Operações
        conta1.depositar(200);
        conta1.sacar(100);

        conta2.depositar(300);
        conta2.sacar(200);

        conta3.depositar(100);
        conta3.sacar(1100);  // Deve ser bloqueado
        conta3.sacar(500);   // Permitido

        // Polimorfismo
        Conta[] contas = { conta1, conta2, conta3 };

        System.out.println("---- SALDOS FINAIS ----");
        for (Conta c : contas) {
            System.out.println("Titular: " + c.getTitular());
            System.out.println("Saldo final: R$ " + String.format("%.2f", c.calcularSaldoFinal()));
            System.out.println("------------------------");
        }
    }
}
