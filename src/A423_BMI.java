import java.util.Scanner;

public class A423_BMI {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        double koerperGewicht, koerperGroesse, koerperGroesseInMeter, bmi;
        char geschlecht;

        System.out.print("Bitte geben Sie Ihre Körpergröße in cm an: ");
        koerperGroesse = tastatur.nextShort();

        System.out.print("Bitte geben Sie jetzt Ihr Gewicht in kg an: ");
        koerperGewicht = tastatur.nextShort();

        System.out.print("Als letztes geben Sie bitte Ihr Geschlecht an m/w: ");
        geschlecht = tastatur.next().charAt(0);

        koerperGroesseInMeter = koerperGroesse / 100;

        bmi = koerperGewicht / (koerperGroesseInMeter * koerperGroesseInMeter);

        if (geschlecht == 'w') {
            if (bmi >= 0 && bmi < 19) {
                System.out.printf("Sie haben Untergewicht\n BMI: %.2f", bmi);
            } else if (bmi >= 19 && bmi < 24) {
                System.out.printf("Sie haben Normalgewicht\n BMI: %.2f", bmi);
            } else if (bmi >= 24) {
                System.out.printf("Sie haben Übergewicht\n BMI: %.2f", bmi);
            } else {
                System.out.println("Sie haben etwas falsch eingegeben.");
            }
        } else {
            if (geschlecht == 'm') {
                if (bmi >= 0 && bmi < 20) {
                    System.out.printf("Sie haben Untergewicht\n BMI: %.2f", bmi);
                } else if (bmi >= 20 && bmi < 25) {
                    System.out.printf("Sie haben Normalgewicht\n BMI: %.2f", bmi);
                } else if (bmi >= 25) {
                    System.out.printf("Sie haben Übergewicht\n BMI: %.2f", bmi);
                } else {
                    System.out.println("Sie haben etwas falsch eingegeben.");
                }
            }
        }

    }
}
