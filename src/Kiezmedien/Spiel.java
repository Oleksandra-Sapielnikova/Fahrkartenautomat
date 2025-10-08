package Kiezmedien;

public class Spiel extends Medium {

  // Attribute
  private int anzahlSpieler;
  
  // Konstruktor(en)
  public Spiel(String titel, int anzahlSpieler) {
    super();
    this.setTitel(titel);
    this.anzahlSpieler = anzahlSpieler;
  }
  
  // (Verwaltungs-) Methoden
  public int getAnzahlSpieler() {
    return anzahlSpieler;
  }

  public void setAnzahlSpieler(int anzahlSpieler) {
    this.anzahlSpieler = anzahlSpieler;
  }
}
