package Raumschiff;

public class RaumschiffTest {
    //Schwierigkeitsgrad 3 Sternchen
    public static void main(String[] args) {
        Raumschiff klingonen = new Raumschiff("IKS Hegh'ta", 100, 1, 100, 100, 100, 2);
        Raumschiff romulaner = new Raumschiff("IRW Khazara", 100, 2, 100, 100, 100, 2);
        Raumschiff vulkanier = new Raumschiff("Ni'Var", 80, 0, 80, 100, 50, 5);

        Ladung l1 = new Ladung("Ferengi Schneckensaft", 200);
        Ladung l2 = new Ladung("Borg-Schrott", 5);
        Ladung l3 = new Ladung("Rote Materie", 2);
        Ladung l4 = new Ladung("Forschungssonde", 35);
        Ladung l5 = new Ladung("Bat'leth Klingonen Schwert", 200);
        Ladung l6 = new Ladung("Plasma-Waffe", 50);
        Ladung l7 = new Ladung("Photonentorpedo", 3);

        klingonen.addLadung(l1);
        klingonen.addLadung(l5);
        romulaner.addLadung(l2);
        romulaner.addLadung(l3);
        romulaner.addLadung(l6);
        vulkanier.addLadung(l4);
        vulkanier.addLadung(l7);

        klingonen.unloadLadung("Photonentorpedo", 60);
        romulaner.abschiessenPhotonentorpedos();
        vulkanier.abschiessenPhaserkanone();
        vulkanier.abschiessenPhaserkanone();
        klingonen.treffer("Ni'Var");
        klingonen.treffer("Ni'Var");
        klingonen.treffer("Ni'Var");

//        String[] logbuch = klingonen.getLogbuch();
//        for(String eintrag : logbuch){
//            System.out.println("\n" + eintrag);
//        }

        romulaner.einsentzenPhotonentorpedos(4);
        vulkanier.einsentzenPhotonentorpedos(5);

        klingonen.ausgebenLadungsverzeichnis();
        klingonen.aufraeumenLadungsverzeichnis();
        klingonen.ausgebenLadungsverzeichnis();
        romulaner.ausgebenLadungsverzeichnis();
        romulaner.aufraeumenLadungsverzeichnis();
        romulaner.ausgebenLadungsverzeichnis();
        vulkanier.ausgebenLadungsverzeichnis();
        vulkanier.aufraeumenLadungsverzeichnis();
        vulkanier.ausgebenLadungsverzeichnis();

        klingonen.einsetzenReparaturAndroiden(6, true, true, true, false);

        System.out.println(vulkanier.toString());
        System.out.println(romulaner.toString());
        System.out.println(klingonen.toString());

        System.out.println(l1.toString());
        System.out.println(l2.toString());
        System.out.println(l3.toString());
        System.out.println(l4.toString());
        System.out.println(l5.toString());
        System.out.println(l6.toString());
        System.out.println(l7.toString());

    }
}
