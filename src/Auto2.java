public class Auto2 {

    //Attribute
    private String hersteller;
    private String bezeichnung;
    private int leistung;

    //Konstruktoren
    public Auto2(){}

    public Auto2(String hersteller, String bezeichnung, int leistung){
        this.hersteller = hersteller;
        this.bezeichnung = bezeichnung;
        this.leistung = leistung;
    }

    //Verwaltungsmethoden
    //getter/setter
    public void setHersteller(String hersteller){
        this.hersteller = hersteller;
    }
    public String getHersteller(){
        return hersteller;
    }

    public void setBezeichnung(String bezeichnung){
        this.bezeichnung = bezeichnung;
    }
    public String getBezeichnung(){
        return bezeichnung;
    }

    public void setLeistung(int leistung){
        this.leistung = leistung;
    }
    public int getLeistung(){
        return leistung;
    }

    //algemeine (weitere) Methoden
    @Override
    public String toString(){
        return "Auto [hersteller= " + getHersteller() + ", bezeichnung= " + getBezeichnung() + ", leistung= " + getLeistung() + "]";
    }

    public void beschleunigen(){}
    public void bremsen(){}
    public void lenken(){}
}
