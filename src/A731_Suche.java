import java.util.Scanner;

public class A731_Suche {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);
        int[] zahlenArray = {33, 5, 3, 5, 9, 7, 11, 23, 23, 3};
        int wert = wertEingabe(tastatur);

        System.out.print("In Array [ ");
        for (int i = 0; i < zahlenArray.length; i++) {
            System.out.print(zahlenArray[i] + " ");
        }
        System.out.print("]\n\n");

        suche(zahlenArray, wert);

    }

    public static int wertEingabe(Scanner tastatur) {
        System.out.println("Geben Sie einen Wert ein: ");
        int wert = tastatur.nextInt();
        return wert;
    }

    public static void suche(int[] zahlenArray, int wert) {
        boolean gefunden = false;
        for (int i = 0; i < zahlenArray.length; i++) {
            if (wert == zahlenArray[i]) {
                gefunden = true;
                break;
            }
        }
        if (gefunden) {
            System.out.print("ist die Zahl " + wert + " gefunden.");
        } else {
            System.out.print("ist die Zahl " + wert + " nicht gefunden.");
        }
    }
}
