import java.util.Scanner;

public class A521_Addieren {
    public static void main(String[] args) {

        Scanner tastatur = new Scanner(System.in);

        int n, z;
        int summe = 0;
        int summeRueckwaerts = 0;

        System.out.print("Geben Sie bitte eine Zahl ein: ");
        n = tastatur.nextInt();
        System.out.println("Die Zahlen werden addiert: ");

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
            summe += i;
        }

        System.out.println("Die Summe beträgt: " + summe);

        System.out.print("Geben Sie bitte eine Zahl ein: ");

        z = tastatur.nextInt();
        System.out.println("Die Zahlen werden addiert: ");

        for (int i = z; i > 0; i--) {
            System.out.println(i);
            summeRueckwaerts += i;
        }

        System.out.println("Die Summe beträgt " + summeRueckwaerts);

    }
}
