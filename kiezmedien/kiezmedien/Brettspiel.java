public class Brettspiel extends Spiel {
  
  // Attribute
  private boolean spielDesJahres;
  
  // Konstruktor(en)
  public Brettspiel(String titel, int anzahlSpieler) {
    super(titel, anzahlSpieler);
  }
  
  // (Verwaltungs-) Methoden
  public double berechneSpaßfaktor() {
    // Berechne Spaßfaktor für Brettspiele
    return 0.0;
  }
  
  public boolean getSpielDesJahres() {
    return spielDesJahres;
  }

  public void setSpielDesJahres(boolean spielDesJahres) {
    this.spielDesJahres = spielDesJahres;
  }
}
