public class AutoTest2 {
    public static void main(String[] args) {
        // Objekterzeugung Auto
        Auto2 a1 = new Auto2();
        Auto2 a2 = new Auto2("BMW", "PKW", 5);

        Halter h1 = new Halter(a1);

        //Objektmanipulation (Attributwerte ändern)
        a1.setHersteller("Audi");
        a1.setBezeichnung("Van");
        a1.setLeistung(7);

        h1.setName("Taras Bulba");
        h1.setAlter(33);
        h1.setAuto(a2);
        h1.setAuto(a1);

        //Ausgabe der Attributwerte
        System.out.println(a1.getHersteller());
        System.out.println(a1.getBezeichnung());
        System.out.println(a1.getLeistung());

        System.out.println(h1.getName());
        System.out.println(h1.getAlter());
        h1.getAutoListe();

        System.out.println(a2);

    }
}
