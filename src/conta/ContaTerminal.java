package conta;

import java.util.Scanner;

public class ContaTerminal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numero;
		String agencia;
		String nomeCliente;
		double saldo;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o seu nome completo: ");
		nomeCliente = sc.nextLine();
		System.out.print("Digite o número da agencia: ");
		agencia = sc.next();
		System.out.print("Digite o número da conta: ");
		numero = sc.nextInt();
		System.out.print("Digite o valor do déposito inicial: R$ ");
		saldo = sc.nextDouble();
		
		System.out.print("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é "
				+ agencia + ", conta " + numero + " e seu saldo R$ ");
		System.out.printf("%.2f", saldo);
		System.out.print(" já está disponível para saque.");
		
		sc.close();
		
		
	}

}
