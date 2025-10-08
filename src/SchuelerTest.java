public class SchuelerTest {
    public static void main (String[] args) {
        //Objekterzeugung
        Schueler s1 = new Schueler();
        Schueler s2 = new Schueler("Kiki", 35);
        Klassenlehrer k1 = new Klassenlehrer("Herr Hebel");

        //Attribute setzen (wenn nötig)
        s1.setName("Moritz");
        s1.setAlter(38);
        s2.setName(s1.getName());
        k1.setSchueler(s1);

        //Attributewerte ausgeben
        System.out.println("Schüler s1 heißt " + s1.getName() + " und er ist " + s1.getAlter() + " Jahre alt.");
        System.out.println("Schüler s2 heißt " + s2.getName() + " und er ist " + s2.getAlter() + " Jahre alt.");
        System.out.println("Klassenlehrer: " + k1.getName() + ".");
    }
}
