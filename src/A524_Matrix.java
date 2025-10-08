import java.util.Scanner;

public class A524_Matrix {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        int eingegebeneZahl;
        int startZahl = 0;

        System.out.print("Bitte geben Sie eine Zahl zwischen 2 und 9 ein: ");
        eingegebeneZahl = tastatur.nextInt();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (enthaeltZahl(startZahl, eingegebeneZahl) || startZahl % eingegebeneZahl == 0 || querSumme(startZahl) == eingegebeneZahl) {
                    System.out.printf("%7s", "*");
                } else {
                    System.out.printf("%7d", startZahl);
                }
                startZahl++;
            }
            System.out.println();
        }
    }


    public static boolean enthaeltZahl(int zahlInEnthaltZahl, int digit) {
        return String.valueOf(zahlInEnthaltZahl).contains(String.valueOf(digit));
    }

    public static int querSumme(int zahlinQuerSumme) {
        int summe = 0;
        while (zahlinQuerSumme > 0) {
            summe += zahlinQuerSumme % 10;
            zahlinQuerSumme /= 10;
        }
        return summe;
    }
}
