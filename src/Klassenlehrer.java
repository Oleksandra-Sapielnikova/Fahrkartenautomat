public class Klassenlehrer {
    private String name;
    private Schueler[] schuelerListe;

    public Klassenlehrer(){}
    public Klassenlehrer(String name){
        this.name = name;
        schuelerListe = new Schueler[35];
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public Schueler[] getSchuelerListe(){
        return schuelerListe;
    }
    public void setSchueler(Schueler schueler){
        schuelerListe[0] = schueler;
    }
}
