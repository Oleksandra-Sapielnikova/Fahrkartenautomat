/*
 * Fahrkartenautomat Übungsprojekt
 * @author Oleksandra Sapielnikova (FI-C 46)
 * @version A2.6 Fahrkartenautomat kommentieren
 *
 * A4.3: Ticketgrenzen im Fahrkartenautomat
 *
 * A5.3: Wiederholung der Eingabe der Ticketanzahl
 * A5.4: Fahrkartenauswahl
 *
 * * A7.4: Das Fahrkartenarray
 */


import java.util.Scanner;

class Fahrkartenautomat {
    public static void main(String[] args) {

        Scanner tastatur = new Scanner(System.in);

        double zuZahlenderBetrag = 0;
        double eingezahlterGesamtbetrag = 0;

        double[] ticketsPreis = {3.0, 3.5, 3.8, 2.0, 8.6, 9.2, 10.0, 9.4, 12.6, 13.8, 25.5, 26.0, 26.5};
        String[] ticketsName = {"Einzelfahrschein AB", "Einzelfahrschein BC", "Einzelfahrschein ABC", "Kurzstrecke AB",
                "Tageskarte AB", "Tageskarte BC", "Tageskarte ABC", "4-Fahrten-Karte AB", "4-Fahrten-Karte BC",
                "4-Fahrten-Karte ABC", "Kleingruppen-Tageskarte AB", "Kleingruppen-Tageskarte BC", "Kleingruppen-Tageskarte ABC"};


        //A6.3.1
        begruessung(ticketsPreis, ticketsName);
        //A6.3.2
        zuZahlenderBetrag = fahrkartenbestellungErfassen(tastatur, ticketsPreis);

        //A6.3.3
        eingezahlterGesamtbetrag = fahrkartenBezahlen(tastatur, zuZahlenderBetrag);

        //A6.3.4
        fahrkartenAusgeben();

        //A6.3.5
        rueckgeldAusgeben(zuZahlenderBetrag, eingezahlterGesamtbetrag);


        tastatur.close();
    }

    public static void begruessung(double[] ticketsPreis, String[] ticketsName) {
        int ticketNummer;
        String ticketName;
        double preis = 0;

        System.out.print("\nHerzlich Willkommen!\n\nWählen Sie ihre Wunschfahrkarte aus:\n\n");

        for (int i = 0; i < ticketsName.length; i++) {
            ticketName = ticketsName[i];
            ticketNummer = i + 1;
            for (int j = 0; j < ticketsPreis.length; j++) {
                preis = ticketsPreis[i];
            }
            System.out.printf("%s [%.2f] (%d)\n", ticketName, preis, ticketNummer);
        }

        System.out.println("\nIhre Wahl: ");

    }

    //Kartenauswahl und Ticketanzahl, A6.3.2
    public static double fahrkartenbestellungErfassen(Scanner tastatur, double[] ticketsPreis) {
        tastatur = new Scanner(System.in);

        double zuZahlenderBetrag = 0.0;

        int artFahrkarte = tastatur.nextInt();

        while (artFahrkarte < 1 || artFahrkarte > 13) {
            System.out.print(">>falsche Eingabe. Mögliche Werte sind von 1 bis 13.<<\n" +
                    "Ihre Wahl: ");

            if (tastatur.hasNextInt()) {
                artFahrkarte = tastatur.nextInt();
            } else {
                System.out.print(">>falsche Eingabe. Mögliche Werte sind von 1 bis 13.<<\n" +
                        "Ihre Wahl: ");
            }
        }


        System.out.print("Anzahl der Tickets: ");
        int ticketsAnzahl = tastatur.nextInt();

        // A5.3: Wiederholung der Eingabe der Ticketanzahl
        while (ticketsAnzahl < 1 || ticketsAnzahl > 10) {
            System.out.print(">> Wählen Sie bitte eine Anzahl von 1 bis 10 Tickets aus. << \n\n" +
                    "Anzahl der Tickets: ");

            if (tastatur.hasNextInt()) {
                ticketsAnzahl = tastatur.nextInt();
            } else {
                System.out.print(">> Wählen Sie bitte eine Anzahl von 1 bis 10 Tickets aus. << \n\n" +
                        "Anzahl der Tickets: ");
            }
        }


        //A5.4: Fahrkartenauswahl
        switch (artFahrkarte) {
            case 1:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[0];
                break;

            case 2:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[1];
                break;

            case 3:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[2];
                break;

            case 4:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[3];
                break;

            case 5:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[4];
                break;

            case 6:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[5];
                break;

            case 7:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[6];
                break;

            case 8:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[7];
                break;

            case 9:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[8];
                break;

            case 10:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[9];
                break;

            case 11:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[10];
                break;

            case 12:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[11];
                break;

            case 13:
                zuZahlenderBetrag = ticketsAnzahl * ticketsPreis[12];
                break;

            default:
                System.out.print(">>falsche Eingabe. Mögliche Werte sind von 1 bis 13.<<\n" +
                        "Ihre Wahl: ");
        }
        return zuZahlenderBetrag;
    }

    public static double fahrkartenBezahlen(Scanner tastatur, double zuZahlenderBetrag) {
        // 2 Geldeinwurf
        double eingezahlterGesamtbetrag = 0.0;
        double nochZuZahlen = 0.0;
        double eingeworfeneMuenze = 0.0;

        while (eingezahlterGesamtbetrag < zuZahlenderBetrag) {
            nochZuZahlen = zuZahlenderBetrag - eingezahlterGesamtbetrag;
            System.out.printf("Noch zu zahlen: %.2f Euro \n", nochZuZahlen); //Ausgabe des Fahrkartenautomaten anpassen
            System.out.print("Eingabe (mind. 5 Cent, höchstens 2 Euro): \n");
            eingeworfeneMuenze = tastatur.nextDouble();


            if (eingeworfeneMuenze == 0.05 || eingeworfeneMuenze == 0.10 || eingeworfeneMuenze == 0.20 ||
                    eingeworfeneMuenze == 0.5 || eingeworfeneMuenze == 1 || eingeworfeneMuenze == 2) {
                eingezahlterGesamtbetrag = eingezahlterGesamtbetrag + eingeworfeneMuenze;

            } else {
                System.out.println(">>Kein gültiges Zahlungmittel");
            }
        }
        return eingezahlterGesamtbetrag;
    }

    public static void fahrkartenAusgeben() {
        System.out.println("\nFahrschein wird ausgegeben");
        for (int i = 0; i < 8; i++) {
            System.out.print("=");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("\n\n");
    }

    public static void rueckgeldAusgeben(double zuZahlenderBetrag, double eingezahlterGesamtbetrag) {

        double rueckgabebetrag = eingezahlterGesamtbetrag - zuZahlenderBetrag;
        if (rueckgabebetrag > 0.0) {
            System.out.printf("Der Rückgabebetrag in Höhe von %.2f Euro ", rueckgabebetrag);
            System.out.println("wird in folgenden Münzen ausgezahlt:");

            while (rueckgabebetrag >= 2.0) { // 2-Euro-Münzen
                System.out.println("2 Euro");
                rueckgabebetrag = rueckgabebetrag - 2.0;
            }
            while (rueckgabebetrag >= 1.0) { // 1-Euro-Münzen
                System.out.println("1 Euro");
                rueckgabebetrag = rueckgabebetrag - 1.0;
            }
            while (rueckgabebetrag >= 0.5) { // 50-Cent-Münzen
                System.out.println("50 Cent");
                rueckgabebetrag = rueckgabebetrag - 0.5;
            }
            while (rueckgabebetrag >= 0.2) { // 20-Cent-Münzen
                System.out.println("20 Cent");
                rueckgabebetrag = rueckgabebetrag - 0.2;
            }
            while (rueckgabebetrag >= 0.1) { // 10-Cent-Münzen
                System.out.println("10 Cent");
                rueckgabebetrag = rueckgabebetrag - 0.1;
            }
            while (rueckgabebetrag >= 0.05) { // 5-Cent-Münzen
                System.out.println("5 Cent");
                rueckgabebetrag = rueckgabebetrag - 0.05;
            }
        }

        System.out.println("\nVergessen Sie nicht, den Fahrschein\n" + "vor Fahrtantritt entwerten zu lassen!\n"
                + "Wir wünschen Ihnen eine gute Fahrt.");

    }
}