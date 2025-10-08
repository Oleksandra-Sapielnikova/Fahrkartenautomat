package Raumschiff;

/**
 * Die Klasse Ladung modelliert eine einzelne Ladungseinheit eines Raumschiffs.
 * Jede Ladung besitzt eine Bezeichnung, eine Mengenangabe und optional eine Referenz
 * auf das zugehörige Raumschiff.
 *
 * @author Oleksa
 * @version 1.0
 */
public class Ladung {
    private String bezeichnung;
    private int menge;
    private Raumschiff raumschiff;

    /**
     * Leerer Standard-Konstruktor.
     */
    public Ladung() {
    }

    /**
     * Konstruktor zur Initialisierung einer Ladung mit Bezeichnung und Menge.
     *
     * @param bezeichnung Die Bezeichnung der Ladung
     * @param menge Die Menge der Ladung
     */
    public Ladung(String bezeichnung, int menge) {
        this.bezeichnung = bezeichnung;
        this.menge = menge;
    }

    public void setBezeichnung(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    public String getBezeichnung() {
        return bezeichnung;
    }

    public void setMenge(int menge) {
        this.menge = menge;
    }

    public int getMenge() {
        return menge;
    }

    public void setRaumschiff(Raumschiff raumschiff) {
        this.raumschiff = raumschiff;
    }

    public Raumschiff getRaumschiff() {
        return raumschiff;
    }

    /**
     * Gibt eine formatierte String-Repräsentation der Ladung zurück.
     *
     * @return String-Darstellung der Ladung
     */
    @Override
    public String toString() {
        return String.format(
                "%s {\n" +
                        " Bezeichnung: %s\n" +
                        " Menge: %d\n" +
                        "}",
                this.getClass().getSimpleName(),
                bezeichnung,
                menge
        );
    }
}
