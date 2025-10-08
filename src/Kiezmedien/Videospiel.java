package Kiezmedien;

public class Videospiel extends Spiel {
  
  // Attribute
  private String plattform;
  
  // Konstruktor(en)
  public Videospiel(String titel, int anzahlSpieler) {
    super(titel, anzahlSpieler);
  }
  
  // (Verwaltungs-) Methoden
  public double berechneSpassfaktor()
  {
    // Berechne Spa�faktor f�r Brettspiele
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
