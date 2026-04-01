package SC;

import java.util.Scanner;

public class EX1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int a, b, c;

		System.out.println("Insira o valor");
		a = ler.nextInt();
		System.out.println("Insira o valor");
		b = ler.nextInt();

		System.out.println("Selecione a operação: Soma(1) Subtração(2) Multiplicação(3) Divisão(4)");
		c = ler.nextInt();

		switch (c) {
		case 1:
			c = a + b;
			System.out.println(c);

			break;
		case 2:
			c = a - b;
			System.out.println(c);

			break;
		case 3:
			c = a * b;
			System.out.println(c);

			break;
		case 4:
			c = a / b;
			System.out.println(c);

			break;
		default:
			System.out.println("Operação invalida");
		}

		ler.close();

	}
}
