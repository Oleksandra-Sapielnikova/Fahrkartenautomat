package Kiezmedien;

public class Medium {

  // Attribute
  private String titel;
  private boolean verliehen;

  // Konstruktor(en)
  public Medium() {}

  public Medium(String titel) {
    this.titel = titel;
  }
  
  // (Verwaltungs-) Methoden
  public boolean sucheInAmazon() {
    // TODO: Steam-Suche anbinden
    return false;
  }

  public boolean leiheMediumAus(int anzahlTage) {
    if (anzahlTage > 0) {
      this.verliehen = true;
      return true;
    }
    // TODO: Steam-Suche anbinden
    return false;
  }

  public boolean gebeMediumZurueck() {
    // TODO: Steam-Suche anbinden
    if (verliehen) {
      verliehen = false;
      return true;
    }
    return false;
  }

  public String getTitel() {
    return titel;
  }

  public void setTitel(String titel) {
    this.titel = titel;
  }

  public boolean getVerliehen() {
    return verliehen;
  }

  public void setVerliehen(boolean verliehen) {
    this.verliehen = verliehen;
  }
}
