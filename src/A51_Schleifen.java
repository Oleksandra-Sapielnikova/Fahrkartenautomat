import java.util.Scanner;

public class A51_Schleifen {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        int a, b;
        boolean nochZeit = true;//1
        boolean lichtAn = true;
//for loop
//        System.out.println("Geben Sie bitte Startwert a ein: ");
//        a = tastatur.nextInt();
//
//        System.out.println("Geben Sie bitte eine Endwert b ein: ");
//        b = tastatur.nextInt();
//
//        for (int i = a; i <= b; i++) {
//            System.out.println(i * i);
//        }
//while loop
//        while (nochZeit == true && lichtAn == true) { // 2
//            System.out.println("Lese weiter Buch.");
//            System.out.print("Habe ich noch Zeit?");
//            nochZeit = tastatur.nextBoolean(); // 3
//            System.out.println("Noch Licht an?");
//            lichtAn = tastatur.nextBoolean();
//        }


        for(int i=0; i<20;i++) {
            if (i == 5 || i == 7) {
                continue;
            }
            if (i == 9) {
                break;
            }
            System.out.println("Hallo "+i);
        }
    }
}
