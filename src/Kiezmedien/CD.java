package Kiezmedien;

public class CD extends Medium {
  
  // Attribute
  private String artist;
  private int anzahlTracks;
  private double gesamtlaenge;
  
  // Konstruktor(en)
  public CD(String titel, String artist) {
    setTitel(titel);
    this.artist = artist;
  }
  
  // (Verwaltungs-) Methoden
  public boolean sucheInSpotify() {
    // TODO: Steam-Suche anbinden
    return false;
  }
  
  public String getArtist() {
    return artist;
  }

  public void setArtist(String artist) {
    this.artist = artist;
  }

  public int getAnzahlTracks() {
    return anzahlTracks;
  }

  public void setAnzahlTracks(int anzahlTracks) {
    this.anzahlTracks = anzahlTracks;
  }

  public double getGesamtlaenge() {
    return gesamtlaenge;
  }

  public void setGesamtlaenge(double gesamtlaenge) {
    this.gesamtlaenge = gesamtlaenge;
  }
}
