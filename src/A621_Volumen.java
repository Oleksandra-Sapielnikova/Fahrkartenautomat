public class A621_Volumen {
    public static void main (String[] args){
        double seite = 3;

        volumenWuerfel(seite);
        volumenWuerfel(5);


    }

    public static void volumenWuerfel( double seite){
        double volumen = 0;
        volumen = Math.pow(seite, 3);

        System.out.println("Summe der Menge: " + volumen);
    }

}
