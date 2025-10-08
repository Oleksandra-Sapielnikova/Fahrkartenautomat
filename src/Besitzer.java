public class Besitzer {
    private String vorname;
    private String nachname;
    private Konto k1;
    private Konto k2;

    public Besitzer(){}

    public Besitzer(String vorname, String nachname, Konto k1, Konto k2){
        this.vorname = vorname;
        this.nachname = nachname;
        this.k1 = k1;
        this.k2 = k2;
    }

    public String getVorname(){
        return vorname;
    }
    public void setVorname(String vorname){
        this.vorname = vorname;
    }

    public String getNachname(){
        return nachname;
    }
    public void setNachname(String nachname){
        this.nachname = nachname;
    }

    public Konto getK1(){
        return k1;
    }
    public void setK1(Konto k1){
        this.k1 = k1;
    }

    public Konto getK2(){
        return k2;
    }
    public void setK2(Konto k2){
        this.k2 = k2;
    }



    public void gesamtUebersicht(){
        System.out.printf("************************************* \nHallo, %s %s! \nSie verfügen über: \n", this.vorname, this.nachname);
        System.out.printf("k1 %s, Kontostand: %.2f Euro. \n", k1.getIban(), k1.getKontostand());
        System.out.printf("k2 %s, Kontostand: %.2f Euro. \n", k2.getIban(), k2.getKontostand());
        System.out.printf("Ihr Gesamtvermögen: %.2f Euro. \n************************************* \n", gesamtGeld());
    }

    public double gesamtGeld(){
        return k1.getKontostand() + k2.getKontostand();
    }


}
