import java.util.Scanner;

public class A421_Rabattsystem {
    public static void main(String[] args) {

        Scanner tastatur = new Scanner(System.in);

        int bestellwert;
        double bestellwertMinusRabatt;

        System.out.println("Bitte geben Sie Ihren Bestellwert ein: ");
        bestellwert = tastatur.nextInt();

        if (bestellwert > 0 && bestellwert < 100) {
            bestellwertMinusRabatt = bestellwert * (1 - 0.10);

            System.out.printf("Der Bestellwert abzüglich Rabatt beträgt %.1f EUR", bestellwertMinusRabatt);
        } else if (bestellwert > 100 && bestellwert < 500) {
            bestellwertMinusRabatt = bestellwert * (1 - 0.15);
            System.out.printf("Der Bestellwert abzüglich Rabatt beträgt %.1f EUR", bestellwertMinusRabatt);
        } else {
            bestellwertMinusRabatt = bestellwert * (1 - 0.2);
            System.out.printf("Der Bestellwert abzüglich Rabatt beträgt %.1f EUR", bestellwertMinusRabatt);
        }

    }

}
