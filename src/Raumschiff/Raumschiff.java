package Raumschiff;

import java.util.Random;
/**
 * Die Klasse Raumschiff modelliert ein Raumschiff mit Systemen wie Schutzschilde,
 * Energieversorgung und Ladung. Methoden dienen der Steuerung von Waffen, dem
 * Reparieren von Systemen und der Verwaltung von Ladung.
 *
 * @author Oleksa
 * @version 1.0
 */
public class Raumschiff {
    private String schiffName;
    private int schutzschildeInProzent;
    private int photonentorpedoAnzahl;
    private int energiversorgungInProzent;
    private int lebenserhaltungssystemeInProzent;
    private int huelleInProzent;
    private int reparaturAndroid;
    private Ladung[] ladungListe;
    private static String[] broadcastKommunikator = new String[100];
    private static int broadcastIndex = 0;

    /**
     * Konstruktor, der ein neues Raumschiff.Raumschiff mit einer Startladung erstellt.
     *
     * @param ladung Anfangsladung des Raumschiffs
     */
    public Raumschiff(Ladung ladung) {
        ladungListe = new Ladung[5];
        setLadung(ladung);
    }

    /**
     * Konstruktor, der ein Raumschiff.Raumschiff mit allen Systemwerten erstellt.
     *
     * @param schiffName Name des Schiffs
     * @param schutzschildeInProzent Prozentwert der Schutzschilde
     * @param photonentorpedoAnzahl Anzahl verfügbarer Torpedos
     * @param energiversorgungInProzent Energieversorgung in Prozent
     * @param lebenserhaltungssystemeInProzent Lebenserhaltung in Prozent
     * @param huelleInProzent Hüllenstatus in Prozent
     * @param reparaturAndroid Anzahl der Reparatur-Androiden
     */
    public Raumschiff(String schiffName, int schutzschildeInProzent, int photonentorpedoAnzahl, int energiversorgungInProzent, int lebenserhaltungssystemeInProzent, int huelleInProzent, int reparaturAndroid) {
        this.schiffName = schiffName;
        this.schutzschildeInProzent = schutzschildeInProzent;
        this.photonentorpedoAnzahl = photonentorpedoAnzahl;
        this.energiversorgungInProzent = energiversorgungInProzent;
        this.lebenserhaltungssystemeInProzent = lebenserhaltungssystemeInProzent;
        this.huelleInProzent = huelleInProzent;
        this.reparaturAndroid = reparaturAndroid;
        this.ladungListe = new Ladung[5];
    }

    public void setSchiffName(String schiffName) {
        this.schiffName = schiffName;
    }

    public String getSchiffName() {
        return schiffName;
    }

    public void setSchutzschildeInProzent(int schutzschildeInProzent) {
        this.schutzschildeInProzent = schutzschildeInProzent;
    }

    public int getSchutzschildeInProzent() {
        return schutzschildeInProzent;
    }

    public void setPhotonentorpedoAnzahl(int photonentorpedoAnzahl) {
        this.photonentorpedoAnzahl = photonentorpedoAnzahl;
    }

    public int getPhotonentorpedoAnzahl() {
        return photonentorpedoAnzahl;
    }

    public void setEnergiversorgungInProzent(int energiversorgungInProzent) {
        this.energiversorgungInProzent = energiversorgungInProzent;
    }

    public int getEnergiversorgungInProzent() {
        return energiversorgungInProzent;
    }

    public void setLebenserhaltungssystemeInProzent(int lebenserhaltungssystemeInProzent) {
        this.lebenserhaltungssystemeInProzent = lebenserhaltungssystemeInProzent;
    }

    public int getLebenserhaltungssystemeInProzent() {
        return lebenserhaltungssystemeInProzent;
    }

    public void setHuelleInProzent(int huelleInProzent) {
        this.huelleInProzent = huelleInProzent;
    }

    public int getHuelleInProzent() {
        return huelleInProzent;
    }

    public void setReparaturAndroid(int reparaturAndroid) {
        this.reparaturAndroid = reparaturAndroid;
    }

    public int getReparaturAndroid() {
        return reparaturAndroid;
    }

    /**
     * Fügt eine Raumschiff.Ladung hinzu, wenn ein freier Platz vorhanden ist.
     *
     * @param ladung Die Raumschiff.Ladung, die geladen werden soll
     */
    public void setLadung(Ladung ladung) {
        for (int i = 0; i < ladungListe.length; i++) {
            if (ladungListe[i] == null) {
                ladungListe[i] = ladung;
                break;
            }
        }
    }

    public Ladung[] getLadungListe() {
        return ladungListe;
    }

    /**
     * Fügt eine Raumschiff.Ladung hinzu und gibt eine Ausgabe auf der Konsole aus.
     * @param ladung Die Raumschiff.Ladung, die hinzugefügt wird
     */
    public void addLadung(Ladung ladung) {
        for (int i = 0; i < ladungListe.length; i++) {
            if (ladungListe[i] == null) {
                ladungListe[i] = ladung;
                System.out.printf("Raumschiff.Raumschiff: %s - wird mit Raumschiff.Ladung: %s geladen. \n", getSchiffName(), ladung.getBezeichnung());
                return;
            }
        }
    }

    /**
     * Voraussetzung: Wenn die Raumschiff.Ladung auf dem Schiff vorhanden ist,
     * entlädt eine bestimmte Menge einer bestimmten Raumschiff.Ladung aus dem Schiff.
     * @param entladungsName Bezeichnung der zu entladenden Raumschiff.Ladung
     * @param entladungAnzahl Anzahl der zu entladenden Einheiten
     */
    public void unloadLadung(String entladungsName, int entladungAnzahl) {
        boolean ladungGefunden = false;

        for (int i = 0; i < ladungListe.length; i++) {
            Ladung ladung = ladungListe[i];
            if (ladung != null && entladungsName.equals(ladung.getBezeichnung())) {
                ladungGefunden = true;

                if (entladungAnzahl >= ladung.getMenge()) {
                    System.out.printf("%n%nNur %d Raumschiff.Ladung %s vom Ladungsverzeichnis konnte entladen werden.%nEs sind keine Einheiten mehr von der Raumschiff.Ladung im Raumschiff.Raumschiff vorhanden.",
                            ladung.getMenge(), ladung.getBezeichnung());
                    ladungListe[i] = null;
                } else {
                    ladung.setMenge(ladung.getMenge() - entladungAnzahl);
                    System.out.printf("%n%nDie gewünschte Raumschiff.Ladung %s vom Ladungsverzeichnis konnte entladen werden.%nNoch %d Einheiten von der Raumschiff.Ladung %s vorhanden.",
                            ladung.getBezeichnung(), ladung.getMenge(), ladung.getBezeichnung());
                }
                break;
            }
        }

        if (!ladungGefunden) {
            System.out.printf("%n%nDie Raumschiff.Ladung %s ist nicht vorhanden!", entladungsName);
        }
    }

    /**
     * Voraussetzung: Wenn einen Photonentorpedo verfügbar ist,
     * schießt den ab und ruft trefer Methode an.
     * Gibt '-=*Click*=-' aus, wenn die Torpedoanzahl equal 0 ist.
     */
    public void abschiessenPhotonentorpedos() {

        if (photonentorpedoAnzahl == 0) {
            nachrichtenAnAlle("-=*Click*=-");
        } else {
            photonentorpedoAnzahl--;
            nachrichtenAnAlle("Photonentorpedo abgeschossen.");

            treffer(this.getSchiffName());
        }
    }

    /**
     * Voraussetzung: Wenn die Energieversorgung des Schiffs genügend ist,
     * schießt eine Phaserkanone ab und ruft trefer Methode an.
     * Sonst gibt '-=*Click*=-' aus.
     */
    public void abschiessenPhaserkanone() {
        if (energiversorgungInProzent <= 50) {
            nachrichtenAnAlle("-=*Click*=-");
        } else {
            energiversorgungInProzent -= 50;
            nachrichtenAnAlle("Phaserkanone abgeschossen.");

            treffer(this.getSchiffName());
        }
    }

    /**
     * Simuliert den Schaden eines Schiffs nach einem Treffer.
     *
     * @param schiffsName Name des getroffenen Schiffs
     */
    public void treffer(String schiffsName) {
        System.out.printf("%n%s wurde getroffen!", schiffsName);
        schutzschildeInProzent -= 50;
        if (schutzschildeInProzent <= 0) {
            schutzschildeInProzent = 0;
            huelleInProzent -= 50;
            energiversorgungInProzent -= 50;
        }
        if (huelleInProzent < 0) {
            huelleInProzent = 0;
        }
        if (energiversorgungInProzent < 0) {
            energiversorgungInProzent = 0;
        }
        if (huelleInProzent == 0) {
            lebenserhaltungssystemeInProzent = 0;
            nachrichtenAnAlle("Alle Lebenserhaltssysteme abgeschaltet.");
        }

    }

    /**
     * Sendet eine Nachricht an alle Schiffe im Broadcastnetz.
     *
     * @param nachricht Die zu sendende Nachricht
     */
    public void nachrichtenAnAlle(String nachricht) {
        if (broadcastIndex < broadcastKommunikator.length) {
            broadcastKommunikator[broadcastIndex] = nachricht;
            broadcastIndex++;
            System.out.printf("%n%s", nachricht);
        }
    }

    /**
     * Liefert das bisherige Logbuch des Schiffs.
     *
     * @return Array aller gesendeten Nachrichten
     */
    public String[] getLogbuch() {
        String[] log = new String[broadcastIndex];
        for (int i = 0; i < broadcastIndex; i++) {
            log[i] = broadcastKommunikator[i];
        }
        return log;
    }

    /**
     * Voraussetzung: Wenn die Photonentorpedo in Raumschiff.Ladung des Schiffs virhanden ist,
     * erhöht der Photonentorpedoanzahl.
     * Ansonst gibt entsprechende Nachricht, dass nichts gefunden werden.
     * Nutzt Klass Raumschiff.Ladung.
     *
     * @param anzahlEinzusentzen Anzahl der Torpedos, die eingesetzt werden sollen
     */
    public void einsentzenPhotonentorpedos(int anzahlEinzusentzen) {
        Ladung torpedoLadung = null;
        for (Ladung l : ladungListe) {
            if (l != null && l.getBezeichnung().equals("Photonentorpedo")) {
                torpedoLadung = l;
                break;
            }
        }

        if (torpedoLadung == null || torpedoLadung.getMenge() == 0) {
            System.out.println("\nKeine Photonentorpedos gefunden!");
            nachrichtenAnAlle("-=*Click*=-");
            return;
        }

        int vorhandeneMenge = torpedoLadung.getMenge();
        int einzusetzen;

        if (anzahlEinzusentzen >= vorhandeneMenge) {
            einzusetzen = vorhandeneMenge;
            torpedoLadung.setMenge(0);
        } else {
            einzusetzen = anzahlEinzusentzen;
            torpedoLadung.setMenge(vorhandeneMenge - einzusetzen);
        }

        setPhotonentorpedoAnzahl(photonentorpedoAnzahl + einzusetzen);

        System.out.printf("%n[%d] Photonentorpedo(s) eingesetzt.%n", einzusetzen);
    }

    /**
     * Gibt alle Ladungen im Ladungsverzeichnis auf der Konsole aus.
     */
    public void ausgebenLadungsverzeichnis() {
        System.out.printf("%n**LADUNGSVERZEICHNIS von %s**%n", schiffName);
        for (Ladung l : ladungListe) {
            if (l != null) {
                System.out.printf("- %s: %d Stück%n", l.getBezeichnung(), l.getMenge());
            }
        }
    }

    /**
     * Entfernt leere Ladungseinträge aus dem Ladungsverzeichnis.
     */
    public void aufraeumenLadungsverzeichnis() {
        for (int i = 0; i < ladungListe.length; i++) {
            if (ladungListe[i] != null && ladungListe[i].getMenge() == 0) {
                ladungListe[i] = null;
            }
        }
    }

    /**
     * Voraussetzung: Wenn Strukturen für die Reparatur ausgewält sind,
     * repariert Systeme mithilfe von Androiden.
     *
     * @param anzahlAndroiden Anzahl verfügbarer Androiden
     * @param schilde Ob Schutzschilde repariert werden sollen
     * @param huelle Ob die Hülle repariert werden soll
     * @param energie Ob die Energieversorgung repariert werden soll
     * @param lebenserhaltung Ob das Lebenserhaltungssystem repariert werden soll
     */
    public void einsetzenReparaturAndroiden(int anzahlAndroiden, boolean schilde, boolean huelle, boolean energie, boolean lebenserhaltung) {
        int andriodenEinzusetzen = Math.min(anzahlAndroiden, reparaturAndroid);

        int strukturenAnzahl = 0;
        if (schilde) strukturenAnzahl++;
        if (huelle) strukturenAnzahl++;
        if (energie) strukturenAnzahl++;
        if (lebenserhaltung) strukturenAnzahl++;

        if (strukturenAnzahl == 0) {
            System.out.println("\nKeine Systeme zur Reparatur ausgewählt.\n");
            return;
        }

        Random rand = new Random();
        int zufallszahl = rand.nextInt(101);

        int reparaturwert = (zufallszahl * andriodenEinzusetzen) / strukturenAnzahl;

        System.out.printf("Reparatur mit %d Androiden, Zufallswert: %d, Reparaturwert pro Struktur: %d%n", andriodenEinzusetzen, zufallszahl, reparaturwert);

        if (schilde) {
            schutzschildeInProzent = Math.min(100, schutzschildeInProzent + reparaturwert);
            System.out.println("Schutzschilde repariert auf: " + schutzschildeInProzent + "%");
        }
        if (huelle) {
            huelleInProzent = Math.min(100, huelleInProzent + reparaturwert);
            System.out.println("Hülle repariert auf: " + huelleInProzent + "%");
        }
        if (energie) {
            energiversorgungInProzent = Math.min(100, energiversorgungInProzent + reparaturwert);
            System.out.println("Energieversorgung repariert auf: " + energiversorgungInProzent + "%");
        }
        if (lebenserhaltung) {
            lebenserhaltungssystemeInProzent = Math.min(100, lebenserhaltungssystemeInProzent + reparaturwert);
            System.out.println("Lebenserhaltungssysteme repariert auf: " + lebenserhaltungssystemeInProzent + "%");
        }
    }

    /**
     * Gibt eine textuelle Darstellung des Raumschiffs zurück.
     *
     * @return Formatierte String-Ausgabe des Raumschiffstatus
     */
    @Override
    public String toString() {
        return String.format(
                "%s {\n" +
                        "  Name: %s\n" +
                        "  Schutzschilde: %d%%\n" +
                        "  Hülle: %d%%\n" +
                        "  Energieversorgung: %d%%\n" +
                        "  Lebenserhaltungssysteme: %d%%\n" +
                        "  Reparatur-Androiden: %d\n" +
                        "}",
                this.getClass().getSimpleName(),
                schiffName,
                schutzschildeInProzent,
                huelleInProzent,
                energiversorgungInProzent,
                lebenserhaltungssystemeInProzent,
                reparaturAndroid
        );
    }


}
