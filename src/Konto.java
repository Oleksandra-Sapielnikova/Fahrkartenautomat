public class Konto {
    private String iban;
    private double kontostand;
    private Besitzer besitzer;

    public Konto() {
    }

    public Konto(String iban, double kontostand) {
        this.iban = iban;
        this.kontostand = kontostand;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getKontostand() {
        return kontostand;
    }

    public void setKontostand(double kontostand) {
        this.kontostand = kontostand;
    }

    public Besitzer getBesitzer(){
        return besitzer;
    }
    public void setBesitzer(Besitzer besitzer){
        this.besitzer = besitzer;
    }

    public void einzahlenGeld(double geldEinzuzahlen) {

        this.kontostand += geldEinzuzahlen;
    }

    public void ueberweisenGeld(Konto zielKonto, double geldZuUeberweisen) {
        if (geldZuUeberweisen <= this.kontostand) {
            this.kontostand -= geldZuUeberweisen;
            zielKonto.einzahlenGeld(geldZuUeberweisen);
            System.out.println("Geld wird überweisen.");
        } else {
            System.out.println("Geld kann  nicht überweisen werden: unzureichendes Guthaben.");
        }
    }

    public void abhebenGeld(double geldAbzuheben) {
        if (geldAbzuheben <= this.kontostand) {
            this.kontostand -= geldAbzuheben;
            // System.out.println("Erfolg! Geld wird abgehabt!");
        } else {
            System.out.println("Fehler! Nicht genügend Guthaben für Abhebung.");
        }
    }
}
