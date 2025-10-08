public class Videospiel extends Spiel {
  
  // Attribute
  private String plattform;
  
  // Konstruktor(en)
  public Videospiel(String _titel, int _anzahlSpieler) {
    super(_titel, _anzahlSpieler);
  }
  
  // (Verwaltungs-) Methoden
  public double berechneSpaßfaktor()
  {
    // Berechne Spaßfaktor für Brettspiele
    return 0.0;
  }
  
  public boolean sucheInSteam()
  {
    // TODO: Steam-Suche anbinden
    return false;
  }
  
  public String getPlattform() {
    return plattform;
  }

  public void setPlattform(String plattform) {
    this.plattform = plattform;
  }



}
