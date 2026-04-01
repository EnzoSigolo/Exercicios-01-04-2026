package SC;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int dia, mes;

		System.out.println("Informe dia: ");
		dia = ler.nextInt();
		System.out.println("Informe mes: ");
		mes = ler.nextInt();
		
		ler.close();

		switch (mes) {
		case 1:
			if (dia >= 20)
				System.out.println("Aquario");
			else
				System.out.println("Capricornio");
			break;
		case 2:
			if (dia >= 19)
				System.out.println("Peixes");
			else
				System.out.println("Aquario");
			break;
		case 3:
			if (dia >= 21)
				System.out.println("Aries");
			else
				System.out.println("Peixes");
			break;
		case 4:
			if (dia >= 20)
				System.out.println("Touro");
			else
				System.out.println("Aries");
			break;
		case 5:
			if (dia >= 21)
				System.out.println("Gemeos");
			else
				System.out.println("Touro");
			break;
		case 6:
			if (dia >= 21)
				System.out.println("Cancer");
			else
				System.out.println("Gemeos");
			break;
		case 7:
			if (dia >= 23)
				System.out.println("Leao");
			else
				System.out.println("Cancer");
			break;
		case 8:
			if (dia >= 23)
				System.out.println("Virgem");
			else
				System.out.println("Leao");
			break;
		case 9:
			if (dia >= 23)
				System.out.println("Libra");
			else
				System.out.println("Virgem");
			break;
		case 10:
			if (dia >= 23)
				System.out.println("Escorpiao");
			else
				System.out.println("Libra");
			break;
		case 11:
			if (dia >= 22)
				System.out.println("Sagitario");
			else
				System.out.println("Escorpiao");
			break;
		case 12:
			if (dia >= 22)
				System.out.println("Capricornio");
			else
				System.out.println("Sagitario");
			break;
		default:
			System.out.println("Mes invalido!");
		}
	}
}
