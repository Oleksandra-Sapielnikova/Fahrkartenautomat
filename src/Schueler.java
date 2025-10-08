public class Schueler {
    //Attribut(e)
    private String name;
    private int alter;
    private Klassenlehrer klassenlehrer;

    //Konstruktoren

    public Schueler(){}
    public Schueler(String name, int alter){
        this.name = name;
        this.alter = alter;
    }

    // Verwaltungsmethoden (getters/setters)
    public String getName(){
    return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getAlter(){
        return alter;
    }
    public void setAlter(int alter){
        this.alter = alter;
    }
    public Klassenlehrer getKlassenlehrer(){
        return klassenlehrer;
    }
    public void setKlassenlehrer(Klassenlehrer klassenlehrer){
        this.klassenlehrer = klassenlehrer;
    }

    // weitere Methoden
}
