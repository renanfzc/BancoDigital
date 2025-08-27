package BancoDigital;

public class Main {

	public static void main(String[] args) {
		Cliente renan = new Cliente();
		renan.setName("Renan");
		
		Conta cc = new ContaCorrente(renan);
		Conta poupanca = new ContaPoupanca(renan);

		cc.depositar(100);
		cc.transferir(100, poupanca);
		
		cc.imprimirExtrato();
		poupanca.imprimirExtrato();

	}

}
