import java.util.Scanner;

public class A623_PCHaendler {

    public static void main(String[] args) {

        Scanner tastatur = new Scanner(System.in);

        // Eingabe
        String artikelText = "Was moechten Sie bestellen: ";
        String artikel = liesString(tastatur, artikelText);

        String anzahlText = "Geben Sie die Anzahl ein: ";
        int anzahl = liesInt(tastatur, anzahlText);

        String nettopreisText = "Geben Sie den Nettopreis ein: ";
        double nettopreis = liesDouble(tastatur, nettopreisText);

        String mwstText = "Geben Sie den Mehrwertsteuersatz in Prozent ein: ";
        double mwst = liesDouble(tastatur, mwstText);

        // Verarbeitung
        double nettogesamtpreis = berechneNettopreis(anzahl, nettopreis);
        double bruttogesamtpreis = berechneBruttopreis(nettogesamtpreis, mwst);

        // Ausgabe
        rechnungausgeben(artikel, anzahl, nettogesamtpreis, bruttogesamtpreis, mwst);
    }

    public static String liesString(Scanner tastatur, String text) {
        tastatur = new Scanner(System.in);

        System.out.print(text);
        text = tastatur.next();

        return text;
    }

    public static int liesInt(Scanner tastatur, String text) {
        tastatur = new Scanner(System.in);

        System.out.print(text);
        int anzahl = tastatur.nextInt();

        return anzahl;
    }

    public static double liesDouble(Scanner tastatur, String text) {
        tastatur = new Scanner(System.in);


        System.out.print(text);
        double eingegebenerWert = tastatur.nextDouble();
        return eingegebenerWert;
    }

    public static double berechneNettopreis(int anzahl, double nettopreis) {
        double nettogsmtpreis = anzahl * nettopreis;
        return nettogsmtpreis;
    }

    public static double berechneBruttopreis(double nettogesamtpreis, double mwst) {
        double bruttoPreis = nettogesamtpreis * (1 + mwst / 100);
        return bruttoPreis;
    }

    public static void rechnungausgeben(String artikel, int anzahl, double nettogesamtpreis, double bruttogesamtpreis, double mwst) {
        Scanner tastatur = new Scanner(System.in);

        System.out.println("Rechnung");
        System.out.printf("Netto:  %-20s %6d %10.2f %n", artikel, anzahl, nettogesamtpreis);
        System.out.printf("Brutto: %-20s %6d %10.2f (%.1f%s)%n", artikel, anzahl, bruttogesamtpreis, mwst, "%");

        tastatur.close();
    }
}
