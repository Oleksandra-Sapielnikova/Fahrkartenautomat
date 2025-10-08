public class Halter {
    private String name;
    private int alter;
    private Auto2[] autoListe;

    public Halter(Auto2 auto){
        autoListe = new Auto2[2];
        setAuto(auto);
    }
    public Halter(String name, int alter, Auto2 auto){
        this.name = name;
        this.alter = alter;
        autoListe = new Auto2[2];
        setAuto(auto);
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void setAlter(int alter){
        this.alter = alter;
    }
    public int getAlter(){
        return alter;
    }

    public void setAuto(Auto2 auto){
       for(int i = 0; i < autoListe.length; i++){
           if (autoListe[i] == null){
               autoListe[i] = auto;
               break;
           }
       }
    }
    public void getAutoListe(){
        System.out.println("Meine Autos: ");
        for(int i = 0; i < autoListe.length; i++){
            if(autoListe[i] != null){
                System.out.println(autoListe[i]);
            }
        }
    }

    public void fahren() {}
}
