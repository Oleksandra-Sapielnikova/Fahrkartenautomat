import java.util.Scanner;

public class Kugel {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        double radius = radiusEingabe(tastatur);

        System.out.printf("Umfang der Kugel ist: %.2f\n\n", umfang(radius));
        System.out.printf("Oberfläche der Kugel ist: %.2f\n\n", oberflaeche(radius));
        System.out.printf("Volumen der Kugel ist: %.2f\n\n", volumen(radius));

    }

    public static double radiusEingabe(Scanner tastatur) {
        System.out.println("Geben Sie Radius ein: ");
        double radius = tastatur.nextDouble();
        return radius;
    }

    public static double umfang(double radius) {
        double umfang = 2 * Math.PI * radius;
        return umfang;
    }

    public static double oberflaeche(double radius) {
        double oberflaeche = 4 * Math.PI * Math.pow(radius, 2);
        return oberflaeche;
    }

    public static double volumen(double radius) {
        double volumen = (4 / 3) * Math.PI * Math.pow(radius, 3);
        return volumen;
    }
}
