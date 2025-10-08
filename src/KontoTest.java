public class KontoTest {
    public static void main(String[] args) {
        Konto k1 = new Konto();
        Konto k2 = new Konto("DE89 7654 2345 0000 0192", 1876.34);
        Besitzer b1 = new Besitzer();

        k1.setIban("DE45 0000 0000 9876 1234");
        k1.setKontostand(98.00);
        b1.setVorname("Taras");
        b1.setNachname("Bulba");
        b1.setK1(k1);
        b1.setK2(k2);

        System.out.printf("Konto 2 - Ihr IBAN ist: %s und Ihr Kontostand ist: %.2f Euro. \n", k2.getIban(), k2.getKontostand());
        k2.einzahlenGeld(24.00);
        System.out.printf("Einzahlung. Ihr aktuelles Kontostand: %.2f Euro.\n", k2.getKontostand());

        System.out.printf("Konto 1 - Ihr IBAN ist: %s und Ihr Kontostand ist: %.2f Euro. \n", k1.getIban(), k1.getKontostand());
        k1.einzahlenGeld(22.00);
        System.out.printf("Einzahlung. Ihr aktuelles Kontostand: %.2f Euro.\n", k1.getKontostand());

        k2.ueberweisenGeld(k1, 200);
        System.out.printf("k2 Kontostand nach Überweisung: %.2f Euro.\n", k2.getKontostand());
        System.out.printf("k1 Kontostand nach Erhalt ist: %.2f Euro.\n", k1.getKontostand());

        k1.ueberweisenGeld(k2, 325);

        b1.gesamtUebersicht();
    }
}
