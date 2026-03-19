import java.util.Scanner;

public class dosenberechung {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		double Radius;
		double Höhe;

		System.out.println("Geben sie Radius an");
		Radius = scanner.nextDouble();

		System.out.println("Geben sie Höhe an");
		Höhe = scanner.nextDouble();

		System.out.println("Umfang ist: " + Umfang(Radius));
		System.out.println("Deckelfläche ist: " + Deckelfläche(Radius));
		System.out.println("Mantelfläche ist:" + Mantelfläche(Radius, Höhe));
		System.out.println("Oberfläche ist:" + Oberfläche(Radius, Höhe));
		System.out.println("Volumen ist:" + Volumen(Radius, Höhe));

	}

	public static double Umfang(double radius) {

		return 2 * Math.PI * radius;

	}

	public static double Deckelfläche(double Radius) {

		return Math.PI * Radius * Radius;

	}

	public static double Mantelfläche(double Radius, double Höhe) {

		return Umfang(Radius) * Höhe;

	}

	public static double Oberfläche(double Radius, double Höhe) {

		return 2 * Deckelfläche(Radius) + Mantelfläche(Radius, Höhe);

	}

	public static double Volumen(double Radius, double Höhe) {

		return Deckelfläche(Radius) * Höhe;

	}
	

}
