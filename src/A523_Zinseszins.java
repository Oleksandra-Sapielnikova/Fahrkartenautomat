import java.util.Scanner;

public class A523_Zinseszins {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        int laufzeit;
        double anlagesumme, zinssatz;
        double endKapital = 0;

        System.out.print("Bitte geben Sie die Laufzeit für den Vertrag an: ");
        laufzeit = tastatur.nextInt();

        System.out.print("Bitte geben Sie an, wie viel Kapital Sie anlegen: ");
        anlagesumme = tastatur.nextDouble();

        System.out.print("Bitte geben Sie den Zinssatz an: ");
        zinssatz = tastatur.nextDouble() / 100;

        for (int i = 1; i <= laufzeit; i++) {
            endKapital = anlagesumme * Math.pow((1 + zinssatz), laufzeit);
        }
        System.out.printf("Eingezahltes Kapital: %.2f Euro", anlagesumme);
        System.out.println();
        System.out.printf("Ausgezahltes Kapital: %.2f Euro", endKapital);
    }

}
