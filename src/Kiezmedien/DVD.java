package Kiezmedien;

public class DVD extends Medium {
  
  // Attribute
  private int anzahlOscars;
  private String regisseur;
  
  // Konstruktor(en)
  public DVD(String titel) {
    this.setTitel(titel);
  }
  
  // (Verwaltungs-) Methoden
  public boolean sucheInAmazon() {
    // TODO: Steam-Suche anbinden
    return false;
  }

  public int getAnzahlOscars() {
    return anzahlOscars;
  }

  public void setAnzahlOscars(int anzahlOscars) {
    this.anzahlOscars = anzahlOscars;
  }

  public String getRegisseur() {
    return regisseur;
  }

  public void setRegisseur(String regisseur) {
    this.regisseur = regisseur;
  }
}
