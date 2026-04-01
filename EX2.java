package SC;

import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int mes;

		System.out.println("Selecione o mes: ");
		mes = ler.nextInt();

		ler.close();

		switch (mes) {
		case 12, 1, 2:
			if (mes == 12) {
				System.out.println("Dezembro");
			} else if (mes == 1) {
				System.out.println("Janeiro");
			} else {
				System.out.println("Fevereiro");
			}
			System.out.println("Verão");
			break;
		case 3, 4, 5:
			if (mes == 3) {
				System.out.println("Março");
			} else if (mes == 4) {
				System.out.println("Abril");
			} else {
				System.out.println("Maio");
			}
			System.out.println("Outono");
			break;
		case 6, 7, 8:
			if (mes == 6) {
				System.out.println("Junho");
			} else if (mes == 7) {
				System.out.println("Julho");
			} else {
				System.out.println("Agosto");
			}
			System.out.println("Inverno");
			break;
		case 9, 10, 11:
			if (mes == 9) {
				System.out.println("Setembro");
			} else if (mes == 10) {
				System.out.println("Outubro");
			} else {
				System.out.println("Novembro");
			}
			System.out.println("Primavera");
		}
	}
}
