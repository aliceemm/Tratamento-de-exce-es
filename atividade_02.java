package TratamentoDeExcecoes;

import java.util.Scanner;

public class atividade_02 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double x=0;
		try {
			System.out.print("Digite uma nota: ");
			x = ler.nextDouble();
		} catch (Exception erro) {
			System.out.println("Informe um valor do tipo inteiro.");
		}
		if (x >= 6) {
			System.out.println("Você está aprovado!");
		} else if (x < 6 && x >= 4) {
			System.out.println("Exame.");
		} else {
			System.out.println("Reprovado.");
		}
		ler.close();

	}
}
